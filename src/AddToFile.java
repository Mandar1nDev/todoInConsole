import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AddToFile implements AddTo{
    private static String path = "";
    /*
    Так как это программа для практики, у меня path задан конкретно, так что вы поменяйте на свой path
     */

    @Override
    public void add(Note note){
        String fileTitle = path+note.getTitle()+".txt";
        File file = new File(fileTitle);
        try{
            Files.writeString(file.toPath(), note.getNote(), StandardCharsets.UTF_8);

        }
        catch (IOException e){
            System.out.println(e);
        }
    }

    @Override
    public Note get(Note s) {
        String title = s.getTitle();
        String root = path+title+".txt";
        File file = new File(root);
        if (!file.exists()){
            System.out.println("Ошибка выдачи");
            return null;
        }
        String text = "";

        try {
            text = Files.readString(file.toPath(), StandardCharsets.UTF_8);
        }
        catch (IOException e){
            System.out.println(e);
        }
        Note note = new Note(file.getName().replace(".txt", ""), text.toString());
        return note;
    }

    @Override
    public void remove(Note s) {
        File file = new File(path+s.getTitle()+".txt");
        if(file.delete()){
            System.out.println("\nУспешное удаление!");
        }
        else{
            System.out.println("\nОшибка при попытке удалить заметку");
        }
    }

    @Override
    public List<String> getAllTitles() {
        List<String> list = new ArrayList<>();
        File dir = new File(path);
        File[] files = dir.listFiles();
        if (files != null){
            for (File file: files){
                if (file.isFile() && file.getName().endsWith(".txt")){
                    list.add(file.getName().replace(".txt", ""));
                }
            }
        }
        list.sort(null);
        return list;
    }
}
