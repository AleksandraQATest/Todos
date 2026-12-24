package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class TodosTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchWhenEmpty() {
        Todos todos = new Todos();

        Task[] expected = {};
        Task[] actual = todos.search("Молоко");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindOneTask() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        Epic epic = new Epic(55, new String[]{"Молоко", "Яйца", "Хлеб"});

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);

        Task[] expected = {epic};
        Task[] actual = todos.search("Молоко");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindSeveralTasks() {
        SimpleTask simpleTask = new SimpleTask(5, "Купить молоко");
        Epic epic = new Epic(55, new String[]{"молоко", "Яйца", "Хлеб"});
        Meeting meeting = new Meeting(
                555,
                "Обсуждение приложения",
                "НетоБанк",
                "Во вторник"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(meeting);
        todos.add(epic);

        Task[] expected = {simpleTask, epic};
        Task[] actual = todos.search("молоко");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindAllTasks() {
        SimpleTask simpleTask = new SimpleTask(5, "Проверить проект");
        Epic epic = new Epic(55, new String[]{"Подготовить проект", "Отчёт"});
        Meeting meeting = new Meeting(
                555,
                "Обсудить проект",
                "НетоБанк",
                "Во вторник"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.search("проект");

        assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindNothing() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");
        Epic epic = new Epic(55, new String[]{"Молоко", "Яйца", "Хлеб"});
        Meeting meeting = new Meeting(
                555,
                "Обсуждение приложения",
                "НетоБанк",
                "Во вторник"
        );

        Todos todos = new Todos();
        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {};
        Task[] actual = todos.search("Отпуск");

        assertArrayEquals(expected, actual);
    }
}