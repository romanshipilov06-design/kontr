public class Main {

    public static void main(String[] args) {

        TaskBoard board = new TaskBoard();

        Task t1 = new Task(1, "Изучить Java", "Иван", 5, false);
        Task t2 = new Task(2, "Сделать проект", "Иван", 4, false);
        Task t3 = new Task(3, "Прочитать книгу", "Пётр", 2, true);
        Task t4 = new Task(4, "Написать тесты", "Иван", 3, false);
        Task t5 = new Task(5, "Исправить ошибки", "Мария", 5, false);
        Task t6 = new Task(6, "Подготовить отчёт", "Пётр", 1, true);

        board.add(t1);
        board.add(t2);
        board.add(t3);
        board.add(t4);
        board.add(t5);
        board.add(t6);

        System.out.println("Все задачи:");
        board.getAll().forEach(System.out::println);

        System.out.println("\nПоиск задачи 1:");
        System.out.println(board.findById(1).orElse(null));

        System.out.println("\nПоиск задачи 100:");
        System.out.println(board.findById(100));

        System.out.println("\nУдаление задачи 6:");
        System.out.println(board.remove(6));

        System.out.println("\nОткрытые задачи Ивана:");
        System.out.println(board.openTitlesFor("Иван"));

        System.out.println("\nГруппировка по исполнителю:");
        board.groupByAssignee().forEach((assignee, tasks) ->
                System.out.println(assignee + ": " + tasks)
        );

        try {
            Task invalid = new Task(
                    -1, "", "Иван", 10, false
            );
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка конструктора: " + e.getMessage());
        }

        try {
            board.add(new Task(
                    1, "Другая задача", "Мария", 3, false
            ));
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка добавления: " + e.getMessage());
        }
    }
}