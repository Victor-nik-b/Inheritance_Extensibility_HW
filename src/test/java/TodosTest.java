import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.javaqa.javaqamvn.services.ManagerTodos.*;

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
        Assertions.assertArrayEquals(expected, actual);
    }

    // тесты ветки SimpleTask
    @Test
    public void shouldGetSimpleTask() {
        Task task = new SimpleTask(15, "Позвонить в поликлинику");

        String expected = "Позвонить в поликлинику";
        String actual = ((SimpleTask) task).getTitle();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldMatchSimpleTaskTrue() {
        Task task = new SimpleTask(15, "Позвонить в поликлинику");
        String query = "Позвонить";

        boolean actual = task.matches(query);
        Assertions.assertTrue(actual);
    }

    @Test
    public void shouldMatchSimpleTaskFalse() {
        Task task = new SimpleTask(15, "Позвонить в поликлинику");
        String query = "Отменить визит";

        boolean actual = task.matches(query);
        Assertions.assertFalse(actual);
    }

    // тесты ветки Epic
    @Test
    public void shouldGetEpic() {
        Task task = new Epic(21, new String[]{"Позвонить", "Отменить"});

        String[] expected = {"Позвонить", "Отменить"};
        String[] actual = ((Epic) task).getSubtasks();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldMatchEpicTrue() {
        Task epic = new Epic(21, new String[]{"Позвонить", "Отменить"});
        String query = "Позвонить";

        // boolean expected = true;
        boolean actual = epic.matches(query);
        Assertions.assertTrue(actual);
    }

    @Test
    public void shouldMatchEpicFalse() {
        Task epic = new Epic(21, new String[]{"Позвонить", "Отменить"});
        String query = "Сделать";

        // boolean expected = false;
        boolean actual = epic.matches(query);
        Assertions.assertFalse(actual);
    }

    // Тесты ветки Meeting

    @Test
    public void shouldMatchTopicMeetingTrue() {
        Task meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");
        String query = "Внедрение";

        // boolean expected = true;
        boolean actual = meet.matches(query);
        Assertions.assertTrue(actual);
    }

    @Test
    public void shouldMatchProjectMeetingTrue() {
        Meeting meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");
        String query = "софт";

        // boolean expected = true;
        boolean actual = meet.matches(query);
        Assertions.assertTrue(actual);
    }

    @Test
    public void shouldMatchMeetingFalse() {
        Meeting meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");
        String query = "Отмена";

        // boolean expected = false;
        boolean actual = meet.matches(query);
        Assertions.assertFalse(actual);
    }

    // тесты класса Task

    @Test
    public void shouldGetTaskId() {
        Task simpleTask = new SimpleTask(15, "Позвонить в поликлинику");
        Task epic = new Epic(21, new String[]{"Позвонить", "Отменить"});
        Task meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");

        int expected = 15;
        int actual = ((SimpleTask) simpleTask).getId();
        Assertions.assertEquals(expected, actual);

        int expectedE = 21;
        int actualE = ((Epic) epic).getId();
        Assertions.assertEquals(expectedE, actualE);

        int expectedM = 31;
        int actualM = ((Meeting) meet).getId();
        Assertions.assertEquals(expectedM, actualM);

    }

    @Test
    public void shouldFindTwoTasks() {
        Task simpleTask = new SimpleTask(15, "Позвонить в поликлинику");
        Task epic = new Epic(21, new String[]{"Позвонить", "Отменить"});
        Task meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meet);

        Task[] expected = {simpleTask, epic};
        Task[] actual = todos.search("Позвонить");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindOneTask() {
        Task simpleTask = new SimpleTask(15, "Позвонить в поликлинику");
        Task epic = new Epic(21, new String[]{"Позвонить", "Отменить"});
        Task meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meet);

        Task[] expected = {meet};
        Task[] actual = todos.search("софт");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindNoneTask() {
        Task simpleTask = new SimpleTask(15, "Позвонить в поликлинику");
        Task epic = new Epic(21, new String[]{"Позвонить", "Отменить"});
        Task meet = new Meeting(31, "Внедрение", "Новый софт", "01.01.2027");

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meet);

        Task[] expected = {};
        Task[] actual = todos.search("Не нашел");
        Assertions.assertArrayEquals(expected, actual);
    }

}
