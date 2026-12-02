import java.util.*;

public class do_any_code {
    public static void main(String[] args) {
        List<Integer>numbers = new ArrayList<>();
        numbers.add(15);
        numbers.add(9);
        numbers.add(20);
        numbers.add(3);
        numbers.add(-11);
        numbers.add(0);

        Collections.sort(numbers);

        System.out.println("sorted numbers...");
        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println("-------------------");

        List<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(10);
        list.add(15);
        list.add(20);

        List<Integer> list2 = new ArrayList<>();
        list2.add(10);
        list2.add(20);
        list2.add(25);

        list.removeAll(list2);
        list.addAll(list2);
        list.set(1, 99);

        System.out.println(list);
        System.out.println(list.get(2));

        // contain method
        // if element present in the list give true other wise false
        System.out.println(list2.contains(51));
        System.out.println(list2.contains(510));
        System.out.println("-------------------");


  // simple nested loop code
        for(int w = 1 ; w <= 3 ; w++){
            for (int x = 1 ; x <= 3 ; x++){
                System.out.println("w = " + w + " , x = " + x);
            }
        }
    }
    
}