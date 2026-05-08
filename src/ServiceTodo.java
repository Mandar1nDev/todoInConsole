import java.util.List;

public class ServiceTodo {
    private final AddTo repository;

    public ServiceTodo(AddTo repository) {
        this.repository = repository;
    }

    public void add(Note note) {
        validateNote(note);
        repository.add(note);
    }

    public Note get(Note note) {
        validateNote(note);
        return repository.get(note);
    }

    public void remove(Note note) {
        validateNote(note);
        repository.remove(note);
    }

    public List<String> getAllTitles() {
        return repository.getAllTitles();
    }

    private void validateNote(Note note) {
        if (note == null) {
            throw new IllegalArgumentException("Заметка не должна быть пустой");
        }

        if (note.getTitle() == null || note.getTitle().isBlank()) {
            throw new IllegalArgumentException("Имя заметки не должно быть пустым");
        }
    }
}
