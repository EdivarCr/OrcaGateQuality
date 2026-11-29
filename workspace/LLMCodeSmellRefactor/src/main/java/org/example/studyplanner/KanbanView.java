package org.example.studyplanner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class KanbanView {
    public enum State {
        TODO, DOING, DONE;
    }

    HabitTracker habitTracker = null;
    TodoTracker todoTracker = null;
    Map<State, List<PlannerMaterial>> kanban = null;

    public KanbanView(HabitTracker habitTracker, TodoTracker todoTracker) {
        this.habitTracker = habitTracker;
        this.todoTracker = todoTracker;
        this.kanban = new HashMap<>();
        this.kanban.put(State.TODO, new ArrayList<>());
        this.kanban.put(State.DOING, new ArrayList<>());
        this.kanban.put(State.DONE, new ArrayList<>());
    }

    public List<PlannerMaterial> getKanbanByState(State state) {
        return kanban.get(state);
    }

    public void addHabitToKanban(State state, Integer id) throws Exception {
        modifyKanban(state, this.habitTracker.getHabitById(id), "Habit not found with id: " + id, true);
    }

    public void addToDoToKanban(State state, Integer id) throws Exception {
        modifyKanban(state, this.todoTracker.getToDoById(id), "ToDo not found with id: " + id, true);
    }

    public void removeHabitFromKanban(State state, Integer id) throws Exception {
        modifyKanban(state, this.habitTracker.getHabitById(id), "No habit found with id: " + id, false);
    }

    public void removeToDoFromKanban(State state, Integer id) throws Exception {
        modifyKanban(state, this.todoTracker.getToDoById(id), "No todo found with id: " + id, false);
    }

    private void modifyKanban(State state, PlannerMaterial item, String errorMessage, boolean add) throws Exception {
        if (item == null) {
            throw new Exception(errorMessage);
        }
        if (add) {
            kanban.get(state).add(item);
        } else {
            kanban.get(state).remove(item);
        }
    }

    public String kanbanView() throws Exception {
        if (kanban == null || kanban.isEmpty()) {
            throw new Exception("No material found");
        }
        String nl = System.lineSeparator();
        return "[ Material ToDo: " + nl + formatMaterials(State.TODO) + nl
                + "Material in progress:" + nl + formatMaterials(State.DOING) + nl
                + "Material completed:" + nl + formatMaterials(State.DONE) + "]";
    }

    private String formatMaterials(State state) {
        List<PlannerMaterial> materials = kanban.get(state);
        if (materials.isEmpty()) {
            return "No material found";
        }
        StringBuilder sb = new StringBuilder();
        for (PlannerMaterial material : materials) {
            sb.append(", ").append(material.toString());
        }
        return sb.toString();
    }
}