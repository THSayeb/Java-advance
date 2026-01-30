import java.util.ArrayList;

public class Magic {
    public static void main(String[] args) {
        
        ArrayList<String> animals = new ArrayList<>();

        animals.add("Tiger");
        animals.add("Lion");
        animals.add("Bear");
        System.out.println("The animals array : " + animals + 
                            "\nanimal count : " + animals.size()
        );

        animals.clear();
        if (animals.isEmpty()) {
            System.out.println("Array is Empty");
            System.out.println("Cleared array : " + animals +
                    "\nobject count : " + animals.size());
        } else {
            System.out.println("Array is not Empty");
            System.out.println("Array : " + animals +
                    "\nCount : " + animals.size());
        }

        animals.add("Dog");
        animals.add("Cat");
        animals.add("Cow");
        System.out.println("Domestic animal array : " + animals +
                "\nCount : " + animals.size());
        
        animals.add("parrot");
        System.out.println("Domestic animal array : " + animals +
                "\nCount : " + animals.size());
        
        animals.remove(2);
        System.out.println("Domestic animal array : " + animals +
                "\nCount : " + animals.size());
    }
}