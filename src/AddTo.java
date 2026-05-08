import java.util.List;

public interface AddTo {
    void add(Note s);
    Note get(Note s);
    void remove(Note s);
    List<String> getAllTitles();
}
