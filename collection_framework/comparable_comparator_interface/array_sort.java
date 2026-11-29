package collection_framework.comparable_comparator_interface;

import java.util.Arrays;

public class array_sort {
    public static void main(String[] args) {
        
        Integer [] arr = { 6 , 3 , 2 , 1 , 4 , 7 , 8 , 9 , 5};

        Arrays.sort(arr , new array_reverse_comparator());
        System.out.println("sorted array.....");

        for(int a : arr) {
            System.out.print(a + " ");
        }

    }

}