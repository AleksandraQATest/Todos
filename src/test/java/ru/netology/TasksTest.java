package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TasksTest {

    @Test
    public void shouldMatchSimpleTaskByTitle() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");

        boolean actual = task.matches("родителям");

        assertTrue(actual);
    }

    @Test
    public void shouldNotMatchSimpleTaskByTitle() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");

        boolean actual = task.matches("Купить");

        assertFalse(actual);
    }

    @Test
    public void shouldMatchEpicByFirstSubtask() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        boolean actual = epic.matches("Мол");

        assertTrue(actual);
    }

    @Test
    public void shouldMatchEpicByMiddleSubtask() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        boolean actual = epic.matches("Яй");

        assertTrue(actual);
    }

    @Test
    public void shouldMatchEpicByLastSubtask() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        boolean actual = epic.matches("Хлеб");

        assertTrue(actual);
    }

    @Test
    public void shouldNotMatchEpic() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        boolean actual = epic.matches("Сыр");

        assertFalse(actual);
    }

    @Test
    public void shouldNotMatchEmptyEpic() {
        String[] subtasks = {};
        Epic epic = new Epic(55, subtasks);

        boolean actual = epic.matches("Молоко");

        assertFalse(actual);
    }

    @Test
    public void shouldMatchMeetingByTopic() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        boolean actual = meeting.matches("Выкатка");

        assertTrue(actual);
    }

    @Test
    public void shouldMatchMeetingByProject() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        boolean actual = meeting.matches("НетоБанка");

        assertTrue(actual);
    }

    @Test
    public void shouldNotMatchMeetingByStart() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        boolean actual = meeting.matches("вторник");

        assertFalse(actual);
    }

    @Test
    public void shouldNotMatchMeeting() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        boolean actual = meeting.matches("Отпуск");

        assertFalse(actual);
    }

    @Test
    public void shouldGetSimpleTaskFields() {
        SimpleTask task = new SimpleTask(5, "Позвонить родителям");

        assertEquals(5, task.getId());
        assertEquals("Позвонить родителям", task.getTitle());
    }

    @Test
    public void shouldGetEpicFields() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        assertEquals(55, epic.getId());
        assertArrayEquals(subtasks, epic.getSubtasks());
    }

    @Test
    public void shouldGetMeetingFields() {
        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        assertEquals(555, meeting.getId());
        assertEquals("Выкатка 3й версии приложения", meeting.getTopic());
        assertEquals("Приложение НетоБанка", meeting.getProject());
        assertEquals("Во вторник после обеда", meeting.getStart());
    }

    @Test
    public void shouldNotChangeEpicThroughConstructorArray() {
        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        subtasks[0] = "Сыр";

        String[] expected = {"Молоко", "Яйца", "Хлеб"};
        assertArrayEquals(expected, epic.getSubtasks());
    }

    @Test
    public void shouldNotChangeEpicThroughGetterArray() {
        Epic epic = new Epic(55, new String[]{"Молоко", "Яйца", "Хлеб"});

        String[] subtasks = epic.getSubtasks();
        subtasks[0] = "Сыр";

        String[] expected = {"Молоко", "Яйца", "Хлеб"};
        assertArrayEquals(expected, epic.getSubtasks());
    }

    @Test
    public void shouldEqualSameObject() {
        Task task = new Task(5);

        assertTrue(task.equals(task));
    }

    @Test
    public void shouldEqualTasksWithSameId() {
        Task first = new Task(5);
        Task second = new Task(5);

        assertTrue(first.equals(second));
    }

    @Test
    public void shouldNotEqualTasksWithDifferentIds() {
        Task first = new Task(5);
        Task second = new Task(10);

        assertFalse(first.equals(second));
    }

    @Test
    public void shouldNotEqualNull() {
        Task task = new Task(5);

        assertFalse(task.equals(null));
    }

    @Test
    public void shouldNotEqualDifferentTaskTypes() {
        Task task = new Task(5);
        SimpleTask simpleTask = new SimpleTask(5, "Купить молоко");

        assertFalse(task.equals(simpleTask));
    }

    @Test
    public void shouldHaveSameHashCodeForEqualTasks() {
        Task first = new Task(5);
        Task second = new Task(5);

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    public void shouldNotMatchBaseTask() {
        Task task = new Task(5);

        boolean actual = task.matches("Молоко");

        assertFalse(actual);
    }
}