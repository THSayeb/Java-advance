import java.util.ArrayList;
import java.util.Scanner;

public class Magic2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> Numbers = new ArrayList<>();
        
        Numbers.add(34,556,5675,324,324);
        for (int x : Numbers) {
            x = input.nextInt();
            Numbers.add(x);
        }

        Numbers.forEach( (a)->{System.out.println(a)});
        Numbers.forEach( (b)->{if(b==49) System.out.println(b) });
    }
}
