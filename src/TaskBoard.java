import java.util.*;
import java.util.stream.Collectors;

public class TaskBoard {

    private final Map<Integer, Task> tasks = new HashMap<>();

    public void add(Task x) {
        Objects.requireNonNull(x, "Задача не должна быть null");

        if (tasks.containsKey(x.getId())) {
            throw new IllegalArgumentException("Задача с таким ID уже существует");
        }

        tasks.put(x.getId(), x);
    }

    public Optional<Task> findById(int id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public boolean remove(int id) {
        return tasks.remove(id) != null;
    }

    public List<Task> getAll() {
        return new ArrayList<>(tasks.values());
    }

    public List<String> openTitlesFor(String assignee) {
        return tasks.values().stream()
                .filter(task -> task.getAssignee().equals(assignee))
                .filter(task -> !task.isDone())
                .sorted(Comparator.comparingInt(Task::getPriority).reversed())
                .map(Task::getTitle)
                .collect(Collectors.toList());
    }

    public Map<String, List<Task>> groupByAssignee() {
        return tasks.values().stream()
                .collect(Collectors.groupingBy(Task::getAssignee));
    }
}