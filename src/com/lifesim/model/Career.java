package com.lifesim.model;

import java.io.Serializable;
import java.util.List;

public class Career implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum Job {
        UNEMPLOYED("Unemployed", 0, 0, 0, Education.Level.NONE),
        FAST_FOOD("Fast Food Worker", 15, 0, 0, Education.Level.NONE),
        CASHIER("Cashier", 22, 10, 5, Education.Level.NONE),
        WAITER("Waiter", 25, 5, 10, Education.Level.NONE),
        OFFICE_CLERK("Office Clerk", 35, 15, 5, Education.Level.HIGH_SCHOOL),
        MECHANIC("Mechanic", 40, 10, 10, Education.Level.HIGH_SCHOOL),
        SALESPERSON("Salesperson", 45, 10, 25, Education.Level.HIGH_SCHOOL),
        NURSE("Nurse", 55, 30, 15, Education.Level.COLLEGE),
        ACCOUNTANT("Accountant", 60, 35, 10, Education.Level.COLLEGE),
        TEACHER("Teacher", 50, 40, 20, Education.Level.COLLEGE),
        PROGRAMMER("Programmer", 80, 45, 10, Education.Level.UNIVERSITY),
        ENGINEER("Engineer", 85, 50, 15, Education.Level.UNIVERSITY),
        MANAGER("Manager", 95, 40, 35, Education.Level.UNIVERSITY),
        LAWYER("Lawyer", 120, 55, 30, Education.Level.MASTERS),
        DOCTOR("Doctor", 150, 60, 20, Education.Level.MASTERS),
        EXECUTIVE("Executive", 200, 50, 45, Education.Level.MASTERS),
        CEO("CEO", 350, 60, 50, Education.Level.PHD),
        RESEARCHER("Researcher", 130, 70, 15, Education.Level.PHD);

        private final String title;
        private final int baseSalary;
        private final int requiredIntelligence;
        private final int requiredCharisma;
        private final Education.Level requiredEducation;

        Job(String title, int baseSalary, int requiredIntelligence, int requiredCharisma,
            Education.Level requiredEducation) {
            this.title = title;
            this.baseSalary = baseSalary;
            this.requiredIntelligence = requiredIntelligence;
            this.requiredCharisma = requiredCharisma;
            this.requiredEducation = requiredEducation;
        }

        public String getTitle() { return title; }
        public int getBaseSalary() { return baseSalary; }
        public int getRequiredIntelligence() { return requiredIntelligence; }
        public int getRequiredCharisma() { return requiredCharisma; }
        public Education.Level getRequiredEducation() { return requiredEducation; }
    }

    private Job currentJob;
    private int experience;
    private int performanceRating;
    private int daysWorked;

    public Career() {
        this.currentJob = Job.UNEMPLOYED;
        this.experience = 0;
        this.performanceRating = 50;
        this.daysWorked = 0;
    }

    public boolean canApply(Job job, int intelligence, int charisma, Education.Level education) {
        return intelligence >= job.getRequiredIntelligence()
                && charisma >= job.getRequiredCharisma()
                && education.ordinal() >= job.getRequiredEducation().ordinal();
    }

    public List<Job> getAvailableJobs(int intelligence, int charisma, Education.Level education) {
        return java.util.Arrays.stream(Job.values())
                .filter(j -> j != Job.UNEMPLOYED && j != currentJob)
                .filter(j -> canApply(j, intelligence, charisma, education))
                .toList();
    }

    public int work(int energy, int fitness) {
        if (currentJob == Job.UNEMPLOYED) return 0;
        daysWorked++;
        experience++;

        double performanceMultiplier = performanceRating / 50.0;
        double energyBonus = energy > 70 ? 1.2 : (energy > 40 ? 1.0 : 0.7);
        double fitnessBonus = 1.0 + (fitness / 200.0);

        int earnings = (int) (currentJob.getBaseSalary() * performanceMultiplier * energyBonus * fitnessBonus);

        if (experience % 30 == 0) {
            performanceRating = Math.min(100, performanceRating + 5);
        }

        return earnings;
    }

    public void applyForJob(Job job) {
        this.currentJob = job;
        this.experience = 0;
        this.performanceRating = 50;
        this.daysWorked = 0;
    }

    public void promote() {
        performanceRating = Math.min(100, performanceRating + 15);
    }

    public void demote() {
        performanceRating = Math.max(10, performanceRating - 20);
    }

    public Job getCurrentJob() { return currentJob; }
    public int getExperience() { return experience; }
    public int getPerformanceRating() { return performanceRating; }
    public int getDaysWorked() { return daysWorked; }

    public String getJobTitle() { return currentJob.getTitle(); }
    public int getSalary() { return currentJob.getBaseSalary(); }
}
