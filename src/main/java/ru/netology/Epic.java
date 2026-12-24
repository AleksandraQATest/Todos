package ru.netology;

public class Epic extends Task {

    private final String[] subtasks;

    public Epic(int id, String[] subtasks) {
        super(id);
        this.subtasks = new String[subtasks.length];

        for (int i = 0; i < subtasks.length; i++) {
            this.subtasks[i] = subtasks[i];
        }
    }

    public String[] getSubtasks() {
        String[] result = new String[subtasks.length];

        for (int i = 0; i < subtasks.length; i++) {
            result[i] = subtasks[i];
        }

        return result;
    }

    @Override
    public boolean matches(String query) {
        for (String subtask : subtasks) {
            if (subtask.contains(query)) {
                return true;
            }
        }
        return false;
    }
}