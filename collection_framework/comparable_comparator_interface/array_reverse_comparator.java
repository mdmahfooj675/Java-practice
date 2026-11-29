package collection_framework.comparable_comparator_interface;

import java.util.Comparator;

public class array_reverse_comparator implements Comparator<Integer> {

    // first way for decending order..
    // @Override 
    // public int compare(Integer o1 , Integer o2) {
    //     return 0 - Integer.compare(o1 , o2);
    // }

    // ==========================================

    // second way for decending order
    @Override 
    public int compare(Integer o1 , Integer o2) {
        return - Integer.compare(o1, o2);
    }

    // ==========================================


    // for accending order..
    // @Override 
    // public int compare(Integer o1 , Integer o2) {
    //     return Integer.compare(o1 , o2);
    // }

}