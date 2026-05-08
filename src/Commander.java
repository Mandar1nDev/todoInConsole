public class Commander {
    private static ServiceTodo serviceToMemory = new ServiceTodo(new AddToMemory());
    private static ServiceTodo serviceToFile = new ServiceTodo(new AddToFile());
    public static void CommanderForMemory(int command, Note note){
        switch (command) {
            case (1):
                serviceToMemory.add(note);
                break;
        }
    }
    public static void CommanderForMemory(int command){
        switch (command){
            case(2):
                String title = UI.printTheTitle(serviceToMemory.getAllTitles());
                Note note = serviceToMemory.get(new Note(title,""));
                UI.printTheNote(note);
                break;
            case(3):
                UI.printTitles(serviceToMemory.getAllTitles());
                break;
            case(4):
                String titleFromMemory = UI.printTheTitle(serviceToMemory.getAllTitles());
                serviceToMemory.remove(new Note(titleFromMemory, ""));
                break;
        }
    }

    public static void CommanderForFile(int command, Note note){
        switch (command){
            case(1):
                serviceToFile.add(note);
        }
    }
    public static void CommanderForFile(int command){
        switch (command){
            case(2):
                String title = UI.printTheTitle(serviceToFile.getAllTitles());
                Note note = serviceToFile.get(new Note(title, ""));
                UI.printTheNote(note);
                break;
            case(3):
                UI.printTheTitle(serviceToFile.getAllTitles());
                break;
            case(4):
                String titleFromFile = UI.printTheTitle(serviceToFile.getAllTitles());
                serviceToFile.remove(new Note(titleFromFile, ""));
                break;
        }
    }
}
