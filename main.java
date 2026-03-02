import java.util.ArrayList;

public class main {
    public static void main(String[] args) {

        System.out.println("===============Lambdas===============");

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(35);
        numbers.add(48);
        // numbers.add(49);
        numbers.add(18);
        numbers.add(13);

        numbers.forEach((x) -> {
            System.out.println(x);
        });

        numbers.forEach((x) -> {
            System.out.print(x + " ");
        });

        numbers.forEach((x) -> {
            if (x == 49)
                System.out.println("Found 49");
        });
    }
}