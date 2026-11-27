package collection_framework;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class module_02_set_interface {
    public static void main(String[] args) {
        
        // =========================================================================
        // java set interface
        // =========================================================================

        // --------------------------
        // set HastSet interface 
        // time complexity -> 0(1)
        // --------------------------

        // it store only unique element 
        // there is no sequnce which element print first and last

        Set<Integer> st = new HashSet<>();

        st.add(10); 
        st.add(10);
        st.add(10);
        st.add(20);
        st.add(20);
        st.add(30);

        System.out.println("only unique element (using HashSet) :  " + st);
        System.out.println("-------------------");

        // use of retainAll() method
        // it print the intersection of both set means common elements

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        set1.add(1);
        set1.add(2);
        set1.add(3);
        set1.add(4);

        set2.add(3);
        set2.add(4);
        set2.add(5);
        set2.add(6);

        System.out.println("element of set1 : " + set1);
        System.out.println("element of set2 : " + set2);

        System.out.println("-------------------");

        System.out.println("before using function : " + set1);
        set1.retainAll(set2);
        System.out.println("after using function : " + set1);

          System.out.println("-------------------");

        // containAll() method 

        System.out.println("elememt of set1 : " + set1);
        System.out.println("element of set2 : " + set2);

        // if all element of set1 is present in the set2 than it print true otherwise false
        System.out.println("set1 containAll set2 : " + set1.containsAll(set2));

        // if all element of set2 is present in the set1 than it print true otherwise false
        System.out.println("set2 containAll set1 : " + set2.containsAll(set1));

          System.out.println("-------------------");

        // --------------------------
        // set LinkedHashSet interface 
        // time complexity -> 0(n)
        // --------------------------

        Set<Integer> St = new LinkedHashSet<>();

        // order preserved means sequence wise

        St.add(40); 
        St.add(10); 
        St.add(10);
        St.add(10);
        St.add(20);
        St.add(20);
        St.add(30);

        System.out.println("only unique element (using LinkedHashSet):  " + St);
        System.out.println("-------------------");



        // --------------------------
        // set Treeset interface 
        // time complexity -> 0(log n)
        // --------------------------

        Set<Integer> ST = new TreeSet<>();

        // it return an shorted set

        ST.add(40); 
        ST.add(10); 
        ST.add(10);
        ST.add(10);
        ST.add(20);
        ST.add(20);
        ST.add(30);

        System.out.println("only unique element (using TreeSet):  " + ST);
        System.out.println("-------------------");


    }
    
}