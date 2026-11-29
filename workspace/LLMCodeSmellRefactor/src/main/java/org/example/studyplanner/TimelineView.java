package org.example.studyplanner;

import java.time.LocalDateTime;

public class TimelineView {

    public String habitDateViewAll(HabitTracker ht) {
        StringBuilder response = new StringBuilder();
        for (Habit habit : ht.getHabits()) {
            appendHabit(response, ht, habit);
        }
        return response.toString();
    }

    private void appendHabit(StringBuilder response, HabitTracker ht, Habit habit) {
        response.append("[ Habit: ").append(habit.getName()).append(". Records: ");
        appendRecords(response, ht, habit.getId());
        response.append("]");
    }

    private void appendRecords(StringBuilder response, HabitTracker ht, int habitId) {
        for (LocalDateTime record : ht.getHabitRecords(habitId)) {
            response.append(ht.formatHabitDate(record)).append(", ");
        }
    }

}