package org.example.studyregistry;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class StudyGoal extends Registry {
    private String goal;
    private List<String> goalRequirements;
    private Boolean isCompleted;
    private LocalDateTime createdDate;
    private Double goalCompletion;
    private StudyObjective studyObjective;
    private StudyPlan studyPlan;
    private String summary;

    public StudyGoal(String name, StudyObjective objective, StudyPlan plan) {
        this.name = name;
        this.studyObjective = objective;
        this.studyPlan = plan;
        goalRequirements = new ArrayList<>();
    }

    public void editActiveCompleted(boolean active, boolean completed) {
        this.isActive = active;
        this.isCompleted = completed;
    }

    public String setGoalSummary() {
        StringBuilder summaryBuilder = new StringBuilder("Goal Summary:\n\n\n");
        appendGoalStatus(summaryBuilder);
        appendRequirements(summaryBuilder);
        appendSectionIfPresent(summaryBuilder, "Plan:\n", this.studyPlan);
        appendSectionIfPresent(summaryBuilder, "Objective:\n", this.studyObjective);
        this.summary = summaryBuilder.toString();
        return this.summary;
    }

    private void appendGoalStatus(StringBuilder builder) {
        if (this.isActive) {
            builder.append("Active Goal:\n").append(this.goal).append("\n\n");
        }
        if (this.isCompleted) {
            builder.append("Completed Goal:\n").append(this.goal).append("\n\n");
        }
    }

    private void appendRequirements(StringBuilder builder) {
        if (this.goalRequirements != null) {
            builder.append("Requirements:\n");
            for (String requirement : this.goalRequirements) {
                builder.append(requirement).append(", ");
            }
        }
    }

    private void appendSectionIfPresent(StringBuilder builder, String header, Object section) {
        if (section != null) {
            builder.append(header).append(section.toString());
        }
    }

    public void addRequirement(String requirement) {
        this.goalRequirements.add(requirement);
    }

    public void resetRequirements() {
        this.goalRequirements.clear();
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void toggleIsCompleted() {
        this.isCompleted = !this.isCompleted;
    }

    public LocalDateTime getLimitDate() {
        return createdDate;
    }

    public void setLimitDate(LocalDateTime limitDate) {
        this.createdDate = limitDate;
    }

    public void addDaysLimitDate(int days) {
        this.createdDate = this.createdDate.plusDays(days);
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }
}