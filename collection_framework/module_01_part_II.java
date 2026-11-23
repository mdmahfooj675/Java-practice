package collection_framework;
// Java Collection Framework -> module I - part II
// collection framework based on the LinkedList

import java.util.LinkedList;
import java.util.Collections;
import java.util.List;
import java.util.Iterator;
import java.util.LinkedList;

public class module_01_part_II {
    public static void main(String[] args) {

        // list or collection -> interface

        // ArrayList -> concrete class
        LinkedList<Integer> list = new LinkedList<>();

        // List<Integer> list = new ArrayList<>();
        // Collection<Integer> collection = new ArrayList<>();

        // add the element to the list using .add method
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.println("element of the list : " + list);
        System.out.println("-------------------");

        list.add(40); // add the element to the list
        System.out.println("after add one element : " + list);
        System.out.println("-------------------");

        // remove the element to the list at a particular index using .remove method
        list.remove(0);
        System.out.println("after remove element at idx 0 : " + list);
        System.out.println("-------------------");

        List<Integer> list2 = new LinkedList<>();
        list2.add(101);
        list2.add(202); // add the element to the list2
        list2.add(303);

        System.out.println("element of list2 : " + list2);
        System.out.println("-------------------");

        // add  and combine the element to the both list in a single list using .addAll method
        list.addAll(list2); 
        System.out.println("combine element of list and list2 : " + list);
        System.out.println("-------------------");

        list.removeAll(list2);
        System.out.println("after remove the list 2 : " + list);
        System.out.println("-------------------");

        System.out.println("size of the list : " + list.size());
        System.out.println("-------------------");

        System.out.println("element of the list2 : " + list2);
        System.out.println("-------------------");

        list2.clear();
        System.out.println("size of list2 : " + list2.size());
        System.out.println("-------------------");

        Iterator<Integer> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println("Element : " + iterator.next());
        }
        System.out.println("-------------------");

        List<Integer> list3 = new LinkedList<>();
        list3.add(51); // it contain idx 0
        list3.add(52); // it contain idx 1
        list3.add(53); // it contain idx 2
        list3.add(54); // it contain idx 3

        // print the element basis on their idx using .get method
        System.out.println("element of idx 0 in list3 : " + list3.get(0));
        System.out.println("element of idx 1 in list3 : " + list3.get(1));
        System.out.println("element of idx 2 in list3 : " + list3.get(2));
        System.out.println("element of idx 3 in list3 : " + list3.get(3));
        System.out.println("-------------------");

        // we can set the element in perticular index with particular element using .set method
        System.out.println("before using the set method : " + list3);
        list3.set(0 , 1001);
        System.out.println("after using the set method : " + list3);
        System.out.println("-------------------");

        // using of toArray method 
        Object[] arr = list3.toArray();
        for(Object obj : arr) {
            System.out.println("objects : " + obj);
        }
        System.out.println("-------------------");


        // contain method
        // if element present in the list give true other wise false
        System.out.println(list3.contains(52));
        System.out.println(list3.contains(510));
        System.out.println("-------------------");


        // how to sort the element in accending or decending
        list.add(33);
        list.add(25);
        list.add(55);
        list.add(62);

        System.out.println("entire element of the list : " + list);
        System.out.println("-------------------");

        // it convert the elemenet into the accending order
        Collections.sort(list);
        System.out.println("after sorting : " + list);
        System.out.println("-------------------");

        // it's convert the element into the decending order
        Collections.sort(list, Collections.reverseOrder());
        System.out.println("after descending sort : " + list);
        System.out.println("-------------------");

        LinkedList<Integer> new_list = (LinkedList<Integer>) list.clone();
        System.out.println("clone element of the list : " + new_list);

        System.out.println("-------------------");

        // isEmpty method give the info about the list is empty or not
        System.out.println("list is empty : " + list.isEmpty());
        System.out.println("list2 is empty : " + list2.isEmpty());
        System.out.println("list3 is empty : " + list3.isEmpty());
        System.out.println("-------------------");

        // indexOf method give the index number of the given element
        System.out.println("idx number of element 62 in list : " + list.indexOf(62));
        System.out.println("-------------------");

        // lastIndexOf method -> it return the index of the last occurance of the element
        list.add(30);
        list.add(44);
        list.add(30);

        System.out.println("entire element of the list : " + list);
        System.out.println("last index of the last occurance of 30 : " + list.lastIndexOf(30));
        System.out.println("-------------------");

        // addFirst and addLast method 
        LinkedList<Integer> ll = new LinkedList<>();
        ll.add(10);
        ll.add(20);
        System.out.println("before using the method : " + ll);

        ll.addFirst(5);
        System.out.println("after using addFirst : " + ll);

        ll.addLast(30);
        System.out.println("after using addLast : " + ll);
        System.out.println("-------------------");

        // getFirst and getLast method
        System.out.println("before using the getFirst method : " + ll);

        System.out.println("using getFirst : " + ll.getFirst());
        System.out.println("using getLast : " + ll.getLast());
        System.out.println("-------------------");

        // peek method -> return the first element (head)
        System.out.println("before using peek method : " + ll);
        System.out.println("peek value of the linked list : " + ll.peek());
        System.out.println("-------------------");

        // offer method -> return the first element (head)
        System.out.println("before using offer method : " + ll);
        System.out.println("using the offer method : " + ll.offer(55));
        System.out.println("after using offer method : " + ll);
        System.out.println("-------------------");

        // pool method -> return the first element (head) and also remove the first element
        System.out.println("before using pool method : " + ll);
        System.out.println("poll value of the linked list : " + ll.poll());
        System.out.println("after using pool method : " + ll);
        System.out.println("-------------------");

        // removeFirst and removeLast method
        System.out.println("before using the removeFirst method : " + ll);

        ll.removeFirst();
        System.out.println("after using removeFirst : " + ll);


        ll.removeLast();
        System.out.println("after using removeLast : " + ll);
        System.out.println("-------------------");

        //

    }

}