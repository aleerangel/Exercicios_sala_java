import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> strings = new ArrayList<>();

        String s1 = "Alexandre";
        String s2 = "Geraldo";
        String s3 = "Bruno";
        String s4 = "Andre";

        strings.add(s1);
        strings.add(s2);
        strings.add(s3);
        strings.add(s4);

        for(String s : strings) {
            System.out.println(s);
        }

        Iterator<String> it = strings.iterator();

        while(it.hasNext()) {
            String s = it.next();

            if(s.startsWith("A")) {
                it.remove();
            }
        }

        for(String s : strings) {
            System.out.println(s);
        }
    }
}