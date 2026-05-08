import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AddToMemory implements AddTo{
    private HashMap<String, Note> hashMap = new HashMap<>();

    @Override
    public void add(Note s) {
        hashMap.put(s.getTitle(),s);
    }

    @Override
    public Note get(Note s) {
        return hashMap.get(s.getTitle());
    }

    @Override
    public void remove(Note s) {
        hashMap.remove(s.getTitle());
    }

    @Override
    public List<String> getAllTitles() {
        List<String> list = new ArrayList<>(hashMap.keySet());
        list.sort(null);
        return list;
    }
}
