package com.lifesim.engine;

import com.lifesim.model.*;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private Person person;
    private final EventSystem eventSystem;
    private final List<String> eventLog;
    private boolean gameOver;

    public GameEngine() {
        this.eventSystem = new EventSystem();
        this.eventLog = new ArrayList<>();
        this.gameOver = false;
    }

    public void startNewGame(String playerName) {
        this.person = new Person(playerName);
        this.eventLog.clear();
        this.gameOver = false;
        addLog("Welcome to Life Simulator, " + playerName + "!");
        addLog("You are 18 years old with $100 to your name.");
        addLog("Make choices to build your life. Good luck!");
        addLog("─".repeat(40));
    }

    public ActionResult performAction(String action) {
        if (gameOver || person == null) {
            return ActionResult.failure("Game is over. Start a new game.");
        }

        ActionResult result = switch (action.toLowerCase()) {
            case "eat" -> eat();
            case "sleep" -> sleep();
            case "work" -> work();
            case "exercise" -> exercise();
            case "study" -> study();
            case "socialize" -> socialize();
            case "doctor" -> visitDoctor();
            case "relax" -> relax();
            case "meditate" -> meditate();
            default -> ActionResult.failure("Unknown action: " + action);
        };

        addLog(result.getFullMessage());

        ActionResult event = eventSystem.tryRandomEvent(person);
        if (event != null) {
            addLog("─ RANDOM EVENT ─");
            addLog(event.getFullMessage());
        }

        if (!person.isAlive()) {
            gameOver = true;
            addLog("═".repeat(40));
            addLog("💀 GAME OVER - " + person.getName() + " has passed away at age " + person.getAge());
            addLog("Days lived: " + person.getTotalDaysLived());
            addLog("Final money: $" + String.format("%.0f", person.getMoney()));
            addLog("Career: " + person.getCareer().getJobTitle());
            addLog("Education: " + person.getEducation().getLevelName());
            addLog("═".repeat(40));
        }

        return result;
    }

    private ActionResult eat() {
        if (person.getStats().getHunger() >= 95) {
            return ActionResult.failure("You're already full!");
        }

        int cost = 10;
        if (!person.canAfford(cost)) {
            person.getStats().modify("hunger", 5);
            person.getStats().modify("happiness", -5);
            person.advanceTime(1);
            return ActionResult.success("You scrounged for some free food. Not great.")
                    .addDetail("Hunger: +5")
                    .addDetail("Happiness: -5");
        }

        person.spend(cost);
        person.getStats().modify("hunger", 30);
        person.getStats().modify("happiness", 5);
        person.getStats().modify("energy", 5);
        person.advanceTime(1);

        return ActionResult.success("You had a decent meal for $" + cost + ".")
                .addDetail("Hunger: +30")
                .addDetail("Happiness: +5")
                .addDetail("Energy: +5");
    }

    private ActionResult sleep() {
        int energyGain = 40;
        int hoursSlept = 8;

        if (person.getStats().getEnergy() >= 90) {
            return ActionResult.failure("You're not tired enough to sleep.");
        }

        person.getStats().modify("energy", energyGain);
        person.getStats().modify("health", 5);

        if (person.getStats().getHunger() > 30) {
            person.getStats().modify("happiness", 5);
        }

        person.advanceTime(hoursSlept);

        return ActionResult.success("You slept for " + hoursSlept + " hours and feel refreshed.")
                .addDetail("Energy: +" + energyGain)
                .addDetail("Health: +5");
    }

    private ActionResult work() {
        if (person.getCareer().getCurrentJob() == Career.Job.UNEMPLOYED) {
            return ActionResult.failure("You need to find a job first! Check the Career panel.");
        }

        if (person.getStats().getEnergy() < 15) {
            return ActionResult.failure("You're too exhausted to work. Get some rest!");
        }

        int earnings = person.getCareer().work(person.getStats().getEnergy(), person.getStats().getFitness());
        person.earn(earnings);
        person.getStats().modify("energy", -25);
        person.getStats().modify("hunger", -15);

        if (person.getStats().getEnergy() < 30) {
            person.getStats().modify("happiness", -5);
        }

        person.advanceTime(8);

        return ActionResult.success("You worked as a " + person.getCareer().getJobTitle() + " and earned $" + earnings + ".")
                .addDetail("Money: +$" + earnings)
                .addDetail("Energy: -25")
                .addDetail("Hunger: -15");
    }

    private ActionResult exercise() {
        if (person.getStats().getEnergy() < 20) {
            return ActionResult.failure("You're too tired to exercise.");
        }

        person.getStats().modify("fitness", 5);
        person.getStats().modify("health", 3);
        person.getStats().modify("energy", -20);
        person.getStats().modify("hunger", -10);
        person.getStats().modify("happiness", 8);
        person.advanceTime(2);

        return ActionResult.success("You had a great workout!")
                .addDetail("Fitness: +5")
                .addDetail("Health: +3")
                .addDetail("Happiness: +8")
                .addDetail("Energy: -20")
                .addDetail("Hunger: -10");
    }

    private ActionResult study() {
        if (person.getStats().getEnergy() < 15) {
            return ActionResult.failure("You're too tired to study.");
        }

        person.getStats().modify("intelligence", 3);
        person.getStats().modify("energy", -15);
        person.getStats().modify("hunger", -5);

        boolean graduated = false;
        if (person.getEducation().isStudying()) {
            graduated = person.getEducation().study();
        }

        person.advanceTime(3);

        ActionResult result = ActionResult.success("You studied hard and learned new things.")
                .addDetail("Intelligence: +3")
                .addDetail("Energy: -15");

        if (graduated) {
            result.addDetail("🎓 GRADUATED: " + person.getEducation().getLevelName() + "!");
            person.getStats().modify("happiness", 30);
        }

        return result;
    }

    private ActionResult socialize() {
        if (person.getStats().getEnergy() < 10) {
            return ActionResult.failure("You're too tired to go out.");
        }

        person.getStats().modify("happiness", 15);
        person.getStats().modify("charisma", 3);
        person.getStats().modify("energy", -10);
        person.getStats().modify("hunger", -5);

        for (Relationship r : person.getRelationships()) {
            r.interact(person.getStats().getCharisma());
        }

        int cost = 15;
        if (person.canAfford(cost)) {
            person.spend(cost);
        }

        person.advanceTime(3);

        return ActionResult.success("You had a great time socializing!")
                .addDetail("Happiness: +15")
                .addDetail("Charisma: +3")
                .addDetail("Energy: -10")
                .addDetail(person.canAfford(cost) ? "Cost: $" + cost : "");
    }

    private ActionResult visitDoctor() {
        int cost = 50;
        if (!person.canAfford(cost)) {
            return ActionResult.failure("You can't afford a doctor visit ($" + cost + ").");
        }

        person.spend(cost);
        person.getStats().modify("health", 30);
        person.getStats().modify("happiness", 5);
        person.advanceTime(3);

        return ActionResult.success("You visited the doctor and feel much better.")
                .addDetail("Health: +30")
                .addDetail("Cost: $" + cost);
    }

    private ActionResult relax() {
        person.getStats().modify("happiness", 10);
        person.getStats().modify("energy", 10);
        person.getStats().modify("health", 2);
        person.advanceTime(2);

        return ActionResult.success("You took some time to relax and unwind.")
                .addDetail("Happiness: +10")
                .addDetail("Energy: +10")
                .addDetail("Health: +2");
    }

    private ActionResult meditate() {
        person.getStats().modify("happiness", 12);
        person.getStats().modify("energy", 8);
        person.getStats().modify("intelligence", 2);
        person.getStats().modify("health", 3);
        person.advanceTime(1);

        return ActionResult.success("You meditated and found inner peace.")
                .addDetail("Happiness: +12")
                .addDetail("Energy: +8")
                .addDetail("Intelligence: +2")
                .addDetail("Health: +3");
    }

    public ActionResult useItem(String itemName) {
        if (!person.getInventory().hasItem(itemName)) {
            return ActionResult.failure("You don't have " + itemName + " in your inventory.");
        }

        Item item = person.getInventory().getItemDetails(itemName);
        if (item == null) return ActionResult.failure("Item not found.");

        person.getInventory().removeItem(itemName);
        person.getStats().modify(item.getStatAffected(), item.getStatBoost());

        return ActionResult.success("Used " + itemName + ".")
                .addDetail(capitalize(item.getStatAffected()) + ": +" + item.getStatBoost());
    }

    public ActionResult buyItem(Item item) {
        if (!person.canAfford(item.getPrice())) {
            return ActionResult.failure("You can't afford " + item.getName() + " ($" + item.getPrice() + ").");
        }

        person.spend(item.getPrice());
        person.getInventory().addItem(item);

        return ActionResult.success("Bought " + item.getName() + " for $" + item.getPrice() + ".")
                .addDetail("Money: -$" + item.getPrice());
    }

    public ActionResult applyForJob(Career.Job job) {
        if (!person.getCareer().canApply(job, person.getStats().getIntelligence(),
                person.getStats().getCharisma(), person.getEducation().getCurrentLevel())) {
            return ActionResult.failure("You don't meet the requirements for " + job.getTitle() + ".")
                    .addDetail("Required Intelligence: " + job.getRequiredIntelligence())
                    .addDetail("Required Charisma: " + job.getRequiredCharisma())
                    .addDetail("Required Education: " + job.getRequiredEducation().getName());
        }

        person.getCareer().applyForJob(job);
        person.getStats().modify("happiness", 15);

        return ActionResult.success("You got hired as a " + job.getTitle() + "! Salary: $" + job.getBaseSalary() + "/day")
                .addDetail("Happiness: +15");
    }

    public ActionResult enrollEducation() {
        Education.Level next = person.getEducation().getNextLevel();
        if (next == null) {
            return ActionResult.failure("You've already achieved the highest education level!");
        }

        if (!person.getEducation().canEnroll(person.getStats().getIntelligence(), person.getMoney())) {
            return ActionResult.failure("Can't enroll in " + next.getName() + ".")
                    .addDetail("Required Intelligence: " + next.getRequiredIntelligence())
                    .addDetail("Cost: $" + next.getCost());
        }

        person.spend(next.getCost());
        person.getEducation().enroll(person.getStats().getIntelligence(), person.getMoney());

        return ActionResult.success("Enrolled in " + next.getName() + "! Keep studying to graduate.")
                .addDetail("Cost: $" + next.getCost());
    }

    private void addLog(String message) {
        if (message != null && !message.isBlank()) {
            eventLog.add(message);
        }
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    public Person getPerson() { return person; }
    public List<String> getEventLog() { return eventLog; }
    public boolean isGameOver() { return gameOver; }

    public List<String> getRecentLog(int count) {
        int size = eventLog.size();
        if (size <= count) return new ArrayList<>(eventLog);
        return new ArrayList<>(eventLog.subList(size - count, size));
    }
}
