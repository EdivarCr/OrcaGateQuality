package org.example.studyregistry;

import org.example.studymaterial.Reference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudyTaskManager {
    private static StudyTaskManager instance;
    private StudyMaterial studyMaterial = StudyMaterial.getStudyMaterial();
    List<Registry> registryList;
    List<String> weekResponsibilities = List.of();

    private StudyTaskManager() {
        this.registryList = new ArrayList<Registry>();
    }

    public static StudyTaskManager getStudyTaskManager() {
        if (instance == null) {
            instance = new StudyTaskManager();
        }
        return instance;
    }

    public List<String> getWeekResponsibilities() {
        return weekResponsibilities;
    }

    public void setUpWeek(WeekSetupParameters parameters) {
        this.weekResponsibilities = new ArrayList<>();
        this.weekResponsibilities.addAll(parameters.toResponsibilitiesList());
    }

    /**
     * @deprecated Use {@link #setUpWeek(WeekSetupParameters)} instead.
     */
    @Deprecated
    @SuppressWarnings("PMD.ExcessiveParameterList")
    public void setUpWeek(String planName, String objectiveTitle, String objectiveDescription, String materialTopic,
                          String materialFormat, String goal, String reminderTitle, String reminderDescription,
                          String mainTaskTitle, String mainHabit, String mainCardStudy) {
        setUpWeek(new WeekSetupParameters()
                .setPlanName(planName)
                .setObjectiveTitle(objectiveTitle)
                .setObjectiveDescription(objectiveDescription)
                .setMaterialTopic(materialTopic)
                .setMaterialFormat(materialFormat)
                .setGoal(goal)
                .setReminderTitle(reminderTitle)
                .setReminderDescription(reminderDescription)
                .setMainTaskTitle(mainTaskTitle)
                .setMainHabit(mainHabit)
                .setMainCardStudy(mainCardStudy));
    }

    public void handleSetUpWeek(List<String> stringProperties) {
        setUpWeek(WeekSetupParameters.fromList(stringProperties));
    }

    public void addRegistry(Registry registry) {
        registryList.add(registry);
    }

    public void removeRegistry(Registry registry) {
        registryList.remove(registry);
    }

    public List<Registry> getRegistryList() {
        return registryList;
    }

    public List<String> searchInRegistries(String text) {
        List<String> response = new ArrayList<>();
        for (Registry registry : registryList) {
            String mix = (registry.getName() != null ? registry.getName() : "");
            if (mix.toLowerCase().contains(text.toLowerCase())) {
                response.add(registry.getName());
            }
        }
        return response;
    }

    public static class WeekSetupParameters {
        private String planName;
        private String objectiveTitle;
        private String objectiveDescription;
        private String materialTopic;
        private String materialFormat;
        private String goal;
        private String reminderTitle;
        private String reminderDescription;
        private String mainTaskTitle;
        private String mainHabit;
        private String mainCardStudy;

        public static WeekSetupParameters fromList(List<String> properties) {
            return new WeekSetupParameters()
                    .setPlanName(properties.get(0))
                    .setObjectiveTitle(properties.get(1))
                    .setObjectiveDescription(properties.get(2))
                    .setMaterialTopic(properties.get(3))
                    .setMaterialFormat(properties.get(4))
                    .setGoal(properties.get(5))
                    .setReminderTitle(properties.get(6))
                    .setReminderDescription(properties.get(7))
                    .setMainTaskTitle(properties.get(8))
                    .setMainHabit(properties.get(9))
                    .setMainCardStudy(properties.get(10));
        }

        public WeekSetupParameters setPlanName(String planName) {
            this.planName = planName;
            return this;
        }

        public WeekSetupParameters setObjectiveTitle(String objectiveTitle) {
            this.objectiveTitle = objectiveTitle;
            return this;
        }

        public WeekSetupParameters setObjectiveDescription(String objectiveDescription) {
            this.objectiveDescription = objectiveDescription;
            return this;
        }

        public WeekSetupParameters setMaterialTopic(String materialTopic) {
            this.materialTopic = materialTopic;
            return this;
        }

        public WeekSetupParameters setMaterialFormat(String materialFormat) {
            this.materialFormat = materialFormat;
            return this;
        }

        public WeekSetupParameters setGoal(String goal) {
            this.goal = goal;
            return this;
        }

        public WeekSetupParameters setReminderTitle(String reminderTitle) {
            this.reminderTitle = reminderTitle;
            return this;
        }

        public WeekSetupParameters setReminderDescription(String reminderDescription) {
            this.reminderDescription = reminderDescription;
            return this;
        }

        public WeekSetupParameters setMainTaskTitle(String mainTaskTitle) {
            this.mainTaskTitle = mainTaskTitle;
            return this;
        }

        public WeekSetupParameters setMainHabit(String mainHabit) {
            this.mainHabit = mainHabit;
            return this;
        }

        public WeekSetupParameters setMainCardStudy(String mainCardStudy) {
            this.mainCardStudy = mainCardStudy;
            return this;
        }

        List<String> toResponsibilitiesList() {
            return Arrays.asList(
                    planName,
                    objectiveTitle,
                    objectiveDescription,
                    materialTopic,
                    materialFormat,
                    goal,
                    reminderTitle,
                    reminderDescription,
                    mainTaskTitle,
                    mainHabit,
                    mainCardStudy
            );
        }
    }
}