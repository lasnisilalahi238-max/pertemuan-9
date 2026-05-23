import java.util.HashSet;

public class Main {
    public static void main(String[] args) {

        HashSet<String> registeredID = new HashSet<>();

        registeredID.add("A01");
        registeredID.add("A02");
        registeredID.add("A01"); // duplikat

        System.out.println("Data ID terdaftar:");
        
        for (String id : registeredID) {
            System.out.println(id);
        }
    }
}