
public class App {
    public static void main(String[] args) throws Exception {
        validator(args);
    }
    public static void validator(String[] args){
        String[] commands = {"add", "list", "summary", "delete"};
        if (args.length >0){
            System.out.println("true");
        }
    }
}
