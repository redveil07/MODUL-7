import java.util.Stack;
import java.util.Scanner;

public class UndoRedo {
    Stack<String> undostack=new Stack<>();
    Stack<String> redostack=new Stack<>();

    public void action(String command) {
        System.out.println("Action: "+command);
        undostack.push(command);
        redostack.clear();
        print(undostack,redostack);
    }

    public void undo(){
        if(undostack.isEmpty())
            System.out.println("Nothing to undo.");
        else{
            String command=undostack.pop();
            redostack.push(command);
            System.out.println("Undo: " +command);
        }
        print(undostack,redostack);
    }

    public void redo(){
        if(redostack.isEmpty())
            System.out.println("Nothing to redo.");
        else{
            String command=redostack.pop();
            undostack.push(command);
            System.out.println("Redo: "+command);
        }
        print(undostack,redostack);
    }

    public static void print(Stack<String> undostack,Stack<String> redostack) {
        System.out.print("Stack Undo : [ ");
        for(String s:undostack) System.out.print(s+" ");
        System.out.println("]");

        System.out.print("Stack Redo : [ ");
        for(String s:redostack)System.out.print(s +" ");
        System.out.println("]");
    }

    public static void main(String[] args) {
        UndoRedo app=new UndoRedo();
        Scanner scanner=new Scanner(System.in);
        String command;

        while (true){
            System.out.println("---------------------------------");
            System.out.println("Ketikkan teks sebagai command.");
            System.out.println("Ketik U untuk melakukan Undo");
            System.out.println("Ketik R untuk melakukan Redo");
            System.out.println("Ketik X untuk mengakhiri program.");
            System.out.print("Command: ");
            command = scanner.nextLine();

            if(command.equalsIgnoreCase("x")) break;
            if(command.equalsIgnoreCase("u")) { app.undo(); }
            else if(command.equalsIgnoreCase("r")){app.redo();}
            else app.action(command);
        }

        scanner.close();
        System.out.println("Program selesai.");
    }
}