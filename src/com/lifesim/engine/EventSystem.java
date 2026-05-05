package com.lifesim.engine;

import com.lifesim.model.Person;
import com.lifesim.model.Relationship;

import java.util.Random;

public class EventSystem {
    private final Random random;
    private static final int EVENT_CHANCE = 15;

    public EventSystem() {
        this.random = new Random();
    }

    public ActionResult tryRandomEvent(Person person) {
        if (random.nextInt(100) >= EVENT_CHANCE) {
            return null;
        }

        int eventType = random.nextInt(25);
        return switch (eventType) {
            case 0 -> foundMoney(person);
            case 1 -> lostWallet(person);
            case 2 -> gotSick(person);
            case 3 -> wonLottery(person);
            case 4 -> carAccident(person);
            case 5 -> gotRaise(person);
            case 6 -> metNewPerson(person);
            case 7 -> inheritance(person);
            case 8 -> foodPoisoning(person);
            case 9 -> gotFired(person);
            case 10 -> foundItem(person);
            case 11 -> exerciseInjury(person);
            case 12 -> goodNews(person);
            case 13 -> badWeather(person);
            case 14 -> birthdayParty(person);
            case 15 -> gotRobbed(person);
            case 16 -> volunteerWork(person);
            case 17 -> inspiration(person);
            case 18 -> neighborHelp(person);
            case 19 -> taxRefund(person);
            case 20 -> unexpectedBill(person);
            case 21 -> freeFood(person);
            case 22 -> stressEvent(person);
            case 23 -> luckyDay(person);
            case 24 -> wildAnimalEncounter(person);
            default -> null;
        };
    }

    private ActionResult foundMoney(Person person) {
        int amount = 10 + random.nextInt(90);
        person.earn(amount);
        return ActionResult.success("🎉 You found $" + amount + " on the ground!")
                .addDetail("Money: +$" + amount);
    }

    private ActionResult lostWallet(Person person) {
        int amount = Math.min(50, (int) person.getMoney());
        if (amount <= 0) return null;
        person.spend(amount);
        person.getStats().modify("happiness", -10);
        return ActionResult.failure("😢 You lost your wallet with $" + amount + " in it.")
                .addDetail("Money: -$" + amount)
                .addDetail("Happiness: -10");
    }

    private ActionResult gotSick(Person person) {
        person.getStats().modify("health", -15);
        person.getStats().modify("energy", -20);
        person.getStats().modify("happiness", -10);
        return ActionResult.failure("🤒 You caught a cold and feel terrible.")
                .addDetail("Health: -15")
                .addDetail("Energy: -20")
                .addDetail("Happiness: -10");
    }

    private ActionResult wonLottery(Person person) {
        int amount = 500 + random.nextInt(4500);
        person.earn(amount);
        person.getStats().modify("happiness", 30);
        return ActionResult.success("🎰 You won $" + amount + " in the lottery!")
                .addDetail("Money: +$" + amount)
                .addDetail("Happiness: +30");
    }

    private ActionResult carAccident(Person person) {
        person.getStats().modify("health", -25);
        int cost = 100 + random.nextInt(400);
        if (person.canAfford(cost)) {
            person.spend(cost);
            return ActionResult.failure("🚗 You were in a car accident! Hospital bill: $" + cost)
                    .addDetail("Health: -25")
                    .addDetail("Money: -$" + cost);
        } else {
            return ActionResult.failure("🚗 You were in a car accident!")
                    .addDetail("Health: -25");
        }
    }

    private ActionResult gotRaise(Person person) {
        if (person.getCareer().getCurrentJob() == com.lifesim.model.Career.Job.UNEMPLOYED) return null;
        person.getCareer().promote();
        person.getStats().modify("happiness", 20);
        return ActionResult.success("📈 Your boss gave you a raise! Performance improved.")
                .addDetail("Performance: +15")
                .addDetail("Happiness: +20");
    }

    private ActionResult metNewPerson(Person person) {
        Relationship newFriend = Relationship.createRandom(random);
        person.getRelationships().add(newFriend);
        person.getStats().modify("happiness", 10);
        return ActionResult.success("👋 You met " + newFriend.getName() + " and became friends!")
                .addDetail("New friend: " + newFriend.getName())
                .addDetail("Happiness: +10");
    }

    private ActionResult inheritance(Person person) {
        int amount = 1000 + random.nextInt(9000);
        person.earn(amount);
        return ActionResult.success("💰 A distant relative left you $" + amount + "!")
                .addDetail("Money: +$" + amount);
    }

    private ActionResult foodPoisoning(Person person) {
        person.getStats().modify("health", -10);
        person.getStats().modify("hunger", -20);
        person.getStats().modify("happiness", -15);
        return ActionResult.failure("🤮 You got food poisoning!")
                .addDetail("Health: -10")
                .addDetail("Hunger: -20")
                .addDetail("Happiness: -15");
    }

    private ActionResult gotFired(Person person) {
        if (person.getCareer().getCurrentJob() == com.lifesim.model.Career.Job.UNEMPLOYED) return null;
        String oldJob = person.getCareer().getJobTitle();
        person.getCareer().applyForJob(com.lifesim.model.Career.Job.UNEMPLOYED);
        person.getStats().modify("happiness", -30);
        return ActionResult.failure("😱 You got fired from your job as " + oldJob + "!")
                .addDetail("Job: Unemployed")
                .addDetail("Happiness: -30");
    }

    private ActionResult foundItem(Person person) {
        person.getStats().modify("happiness", 8);
        return ActionResult.success("📦 You found a useful item on the street!")
                .addDetail("Happiness: +8");
    }

    private ActionResult exerciseInjury(Person person) {
        person.getStats().modify("health", -8);
        person.getStats().modify("fitness", -5);
        return ActionResult.failure("🤕 You pulled a muscle while exercising.")
                .addDetail("Health: -8")
                .addDetail("Fitness: -5");
    }

    private ActionResult goodNews(Person person) {
        person.getStats().modify("happiness", 15);
        return ActionResult.success("📰 You received some wonderful news today!")
                .addDetail("Happiness: +15");
    }

    private ActionResult badWeather(Person person) {
        person.getStats().modify("happiness", -5);
        person.getStats().modify("energy", -5);
        return ActionResult.failure("🌧️ Terrible weather ruined your plans.")
                .addDetail("Happiness: -5")
                .addDetail("Energy: -5");
    }

    private ActionResult birthdayParty(Person person) {
        person.getStats().modify("happiness", 25);
        person.getStats().modify("hunger", 15);
        int gift = 20 + random.nextInt(80);
        person.earn(gift);
        return ActionResult.success("🎂 Someone threw you a surprise birthday party!")
                .addDetail("Happiness: +25")
                .addDetail("Hunger: +15")
                .addDetail("Gift money: +$" + gift);
    }

    private ActionResult gotRobbed(Person person) {
        int amount = Math.min(200, (int) person.getMoney());
        if (amount <= 0) return null;
        person.spend(amount);
        person.getStats().modify("happiness", -25);
        return ActionResult.failure("🔫 You got mugged! Lost $" + amount + ".")
                .addDetail("Money: -$" + amount)
                .addDetail("Happiness: -25");
    }

    private ActionResult volunteerWork(Person person) {
        person.getStats().modify("happiness", 15);
        person.getStats().modify("charisma", 5);
        return ActionResult.success("🤝 You volunteered at a local shelter. Felt great!")
                .addDetail("Happiness: +15")
                .addDetail("Charisma: +5");
    }

    private ActionResult inspiration(Person person) {
        person.getStats().modify("intelligence", 5);
        person.getStats().modify("happiness", 10);
        return ActionResult.success("💡 You had a flash of inspiration!")
                .addDetail("Intelligence: +5")
                .addDetail("Happiness: +10");
    }

    private ActionResult neighborHelp(Person person) {
        person.getStats().modify("happiness", 8);
        person.getStats().modify("charisma", 3);
        return ActionResult.success("🏠 You helped your neighbor, and they thanked you warmly.")
                .addDetail("Happiness: +8")
                .addDetail("Charisma: +3");
    }

    private ActionResult taxRefund(Person person) {
        int amount = 100 + random.nextInt(400);
        person.earn(amount);
        return ActionResult.success("💵 You received a tax refund of $" + amount + "!")
                .addDetail("Money: +$" + amount);
    }

    private ActionResult unexpectedBill(Person person) {
        int amount = 50 + random.nextInt(200);
        if (!person.canAfford(amount)) return null;
        person.spend(amount);
        person.getStats().modify("happiness", -10);
        return ActionResult.failure("📮 An unexpected bill of $" + amount + " arrived.")
                .addDetail("Money: -$" + amount)
                .addDetail("Happiness: -10");
    }

    private ActionResult freeFood(Person person) {
        person.getStats().modify("hunger", 30);
        person.getStats().modify("happiness", 10);
        return ActionResult.success("🍕 A coworker brought free food for everyone!")
                .addDetail("Hunger: +30")
                .addDetail("Happiness: +10");
    }

    private ActionResult stressEvent(Person person) {
        person.getStats().modify("happiness", -15);
        person.getStats().modify("energy", -10);
        person.getStats().modify("health", -5);
        return ActionResult.failure("😰 You're feeling extremely stressed out.")
                .addDetail("Happiness: -15")
                .addDetail("Energy: -10")
                .addDetail("Health: -5");
    }

    private ActionResult luckyDay(Person person) {
        person.getStats().modify("happiness", 20);
        int bonus = 50 + random.nextInt(150);
        person.earn(bonus);
        return ActionResult.success("🍀 It's your lucky day! Everything went perfectly.")
                .addDetail("Happiness: +20")
                .addDetail("Bonus: +$" + bonus);
    }

    private ActionResult wildAnimalEncounter(Person person) {
        if (random.nextBoolean()) {
            person.getStats().modify("happiness", 15);
            return ActionResult.success("🐕 A friendly stray dog followed you around today!")
                    .addDetail("Happiness: +15");
        } else {
            person.getStats().modify("health", -5);
            return ActionResult.failure("🐝 You got stung by a bee!")
                    .addDetail("Health: -5");
        }
    }
}
