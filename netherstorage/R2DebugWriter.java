package netherstorage;

public class R2DebugWriter {
    public static String Prefix = "[NetherStorage]: ";
    static void WriteLine(String message){
        System.out.println(Prefix + message);
    }
}
