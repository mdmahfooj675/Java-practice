package collection_framework;
// java queue frame work
// queue linked list implementation

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class module_02_queue_Interface {
    public static void main(String[] args) {

        // =========================================================================
        // java queue interface
        // =========================================================================

        System.out.println("queue linked list implementation...");
        System.out.println("-------------------");

        Queue<Integer> q = new LinkedList<>();

        // add the element and not throw any exception handling
        q.offer(10);
        q.offer(20);
        q.offer(30);
        q.offer(40);

        System.out.println("queue : " + q);
        System.out.println("-------------------");

        System.out.println("removing the first element : " + q.poll());
        System.out.println("-------------------");

        System.out.println("updated queue : " + q);
        System.out.println("-------------------");

        System.out.println("first element : " + q.peek());

        // =========================================================================

        // queue deque implementation
        System.out.println("queue deque implementation....");
        System.out.println("-------------------");

        Deque<Integer> Q = new ArrayDeque<>();
        
        Q.offer(20); // simple add the element
        Q.addFirst(10); // it add the element in the first
        Q.addLast(30); // it add the element in the last

        System.out.println("deque : " + Q);

        System.out.println("return the head or first element of the queue : " + Q.peek());
        System.out.println("-------------------");


        System.out.println("return the last elemeent using peek : " + Q.peekLast());
        System.out.println("-------------------");


        System.out.println("return the first element : " + Q.peekFirst());
        System.out.println("-------------------");

        Q.pollLast(); // it remove the last element 
        System.out.println("updatedn queue (removing last element) : " + Q);
        System.out.println("-------------------");

        Q.pollFirst();
        System.out.println("updated queue (removing first element) : " + Q);
        System.out.println("-------------------");
        

        // =========================================================================

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40); // arrangle like a plates last one is placed on the upper

        System.out.println("stack : " + stack);
        System.out.println("-------------------");

        System.out.println("removing element using pop : " + stack.pop());
        System.out.println("updated stack : " + stack);
        System.out.println("-------------------");

        System.out.println("top element : " + stack.peek());
        System.out.println("-------------------");

        // =========================================================================
        Queue<Integer> pq = new PriorityQueue<>();

        // in priority deque in case of integers
        // less integers has high priority and it print accordingly

        // it all about min heap means less integer has more priority
        System.out.println(" it all about min heap means less integer has more priority..");
        pq.offer(40);
        pq.offer(30);
        pq.offer(10);
        pq.offer(20);

        System.out.println("priority deque (min heap): " + pq);
        System.out.println("-------------------");

        System.out.println("after poll : " + pq.poll()); // poll always remove the top element 
        System.out.println("priority deque (min heap): " + pq);
        System.out.println("-------------------");

        System.out.println("after poll : " + pq.poll());
        System.out.println("priority deque (min heap): " + pq);
        System.out.println("-------------------");


        // =========================================================================
        Queue<Integer> PQ = new PriorityQueue<>((a,b)->b-a);

        // in priority deque in case of integers
        // high value has high priority and it print accordingly

        // it all about max heap means 
        System.out.println(" it all about min heap means less integer has more priority..");
        PQ.offer(40);
        PQ.offer(50);
        PQ.offer(30);
        PQ.offer(10);
        PQ.offer(20);

        System.out.println("priority deque (max heap): " + PQ);
        System.out.println("-------------------");

        System.out.println("after poll : " + PQ.poll()); // poll always remove the top element 
        System.out.println("priority deque (max heap): " + PQ);
        System.out.println("-------------------");

        System.out.println("after poll : " + PQ.poll());
        System.out.println("priority deque (max heap): " + PQ);
        System.out.println("-------------------");

    }

}