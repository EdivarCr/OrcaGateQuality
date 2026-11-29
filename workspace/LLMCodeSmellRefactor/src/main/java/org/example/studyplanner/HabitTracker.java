package org.example.studyplanner;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class HabitTracker {
    private List<Habit> habits;
    private Map<Integer, List<LocalDateTime>> tracker;
    private Integer nextId;

    private static HabitTracker instance;

    public static HabitTracker getHabitTracker() {
        if (instance == null) {
            instance = new HabitTracker();
        }
        return instance;
    }

    private HabitTracker() {
        this.habits = new ArrayList<>();
        this.tracker = new HashMap<>();
        this.nextId = 1;
    }

    @Override
    public String toString() {
        StringBuilder response = new StringBuilder();
        for (Habit habit : habits) {
            response.append(habit.toString()).append(", ");
        }
        return "Habits: " + response.toString();
    }

    public Habit getHabitById(Integer id) {
        return this.habits.stream()
                .filter(habit -> Objects.equals(habit.getId(), id))
                .findFirst().orElse(null);
    }

    public List<Habit> getHabits() {
        return this.habits;
    }

    public String formatHabitDate(LocalDateTime date) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return date.format(formatter);
    }

    public List<Integer> getTrackerKeys() {
        return this.tracker.keySet().stream().toList();
    }

    public int addHabit(String name, String motivation, LocalTime dailyDedication, LocalDateTime startDate, Boolean isConcluded) {
        Habit habit = new Habit(name, motivation, dailyDedication, this.nextId, startDate, isConcluded);
        return registerHabit(habit);
    }

    @SuppressWarnings("PMD.ExcessiveParameterList")
    public int addHabit(String name, String motivation, Integer dailyMinutesDedication, Integer dailyHoursDedication, Integer year, Integer month, Integer day, Integer hour, Integer minute, Integer seconds, Boolean isConcluded) {
        LocalTime lt = LocalTime.of(dailyHoursDedication, dailyMinutesDedication);
        LocalDateTime startDate = LocalDateTime.of(year, month, day, hour, minute, seconds);
        return addHabit(name, motivation, lt, startDate, isConcluded);
    }

    public int handleAddHabitAdapter(List<String> stringProperties, List<Integer> intProperties, boolean isConcluded) {
        LocalTime lt = LocalTime.of(intProperties.get(1), intProperties.get(0));
        LocalDateTime startDate = LocalDateTime.of(
                intProperties.get(2),
                intProperties.get(3),
                intProperties.get(4),
                intProperties.get(5),
                intProperties.get(6),
                intProperties.get(7)
        );
        return addHabit(stringProperties.get(0), stringProperties.get(1), lt, startDate, isConcluded);
    }

    public int addHabit(String name, String motivation) {
        Habit habit = new Habit(name, motivation, this.nextId);
        return registerHabit(habit);
    }

    private int registerHabit(Habit habit) {
        this.habits.add(habit);
        int response = this.nextId;
        this.tracker.put(this.nextId, new ArrayList<>());
        this.nextId++;
        return response;
    }

    public void addHabitRecord(Integer id) {
        tracker.get(id).add(LocalDateTime.now());
    }

    public void toggleConcludeHabit(Integer id) {
        for (Habit habit : this.habits) {
            if (habit.getId().equals(id)) {
                habit.setIsConcluded(!habit.getIsConcluded());
            }
        }
    }

    public void removeHabit(Integer id) {
        this.habits.removeIf(habit -> habit.getId().equals(id));
        this.tracker.remove(id);
    }

    public List<LocalDateTime> getHabitRecords(Integer id) {
        return this.tracker.get(id);
    }

    public List<String> searchInHabits(String search) {
        List<String> habits = new ArrayList<>();
        String lowerSearch = search.toLowerCase();
        for (Habit habit : this.habits) {
            if (habit.getName().toLowerCase().contains(lowerSearch) || habit.getMotivation().toLowerCase().contains(lowerSearch)) {
                habits.add(habit.toString());
            }
        }
        return habits;
    }
}