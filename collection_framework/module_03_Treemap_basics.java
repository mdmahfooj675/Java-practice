package collection_framework;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class module_03_Treemap_basics {
    public static void main(String[] args) {
        

        // =========================================================================
        // java map interface
        // map interface implement of Tree map
        // =========================================================================

        System.out.println("=========================================================================");
        System.out.println("map interface method");
        System.out.println("map interface implement of Tree map");
        System.out.println("=========================================================================");

        Map<Integer , String> num = new TreeMap<>();

        // put method use to insert the key value pairs in the map interface
        num.put(1 , "one");
        num.put(2 , "two");
        num.put(3 , "three");
        num.put(4 , "four");
        num.put(5 , "five");
        num.put(6 , "six");
        num.put(7 , "seven");

        System.out.println("num : " + num);
        System.out.println("---------------------------------------------------------");

        Map<Integer, String> Num = new TreeMap<>();

        Num.put(8 , "eight");
        System.out.println("before using method (Num) : " + Num);

        // putAll method add the all key value pair present in the mapping into the table
        Num.putAll(num);
        System.out.println("after using putAll method (Num) : " + Num);
        System.out.println("-----------------------------------------------------------");

        // deletion 
        System.out.println("before using remove method : " + Num);
        Num.remove(8);
        System.out.println("updated Num (using remove method) : " + Num);
        System.out.println("-----------------------------------------------------------");

        Num.put(8 , "eight");
        System.out.println("updated num : " + Num);
        System.out.println("-----------------------------------------------------------");

        System.out.println("size of the table : " + Num.size());
        System.out.println("-----------------------------------------------------------");

        //putIfPresent -> if K/V not presnt then it add 
        System.out.println("Num : " + Num);

        Num.putIfAbsent(9, "nine");
        Num.putIfAbsent(10 , "ten");
        System.out.println("updated table : " + Num);
        System.out.println("-----------------------------------------------------------");

        // get -> print the value crossponding to the key name
        System.out.println("value of 1 : " + Num.get(1));
        System.out.println("value of 2 : " + Num.get(2));
        System.out.println("value of 3 : " + Num.get(3));
        System.out.println("value of 4 : " + Num.get(4));
        System.out.println("value of 5 : " + Num.get(5));
        System.out.println("value of 6 : " + Num.get(6));
        System.out.println("value of 7 : " + Num.get(7));
        System.out.println("value of 8 : " + Num.get(8));
        System.out.println("value of 9 : " + Num.get(9));
        System.out.println("value of 10 : " + Num.get(10));
   
        System.out.println("-----------------------------------------------------------");

        // getOrDefault -> find the value of crossponding key 
        // if not found print the default value which provided into the method

        System.out.println("Num : " + Num);

        System.out.println("value of 11 : " + Num.getOrDefault(11, "eleven"));
        System.out.println("updated table : " + Num);
        System.out.println("-----------------------------------------------------------");

        // containsKey() -> find key is present or not
        System.out.println("5 is present : " + Num.containsKey(5));
        System.out.println("15 is present : " + Num.containsKey(15));
        System.out.println("-----------------------------------------------------------");

        // containsValue() -> check the value is present
        System.out.println("(six value) is present : " + Num.containsValue("six"));
        System.out.println("(twenty) value is present : " + Num.containsValue("twenty"));
              System.out.println("-----------------------------------------------------------");

        // replace() -> replace the value of the particular key
        System.out.println("before using replace method : " + Num);
        Num.replace(1, "One");
        System.out.println("updated Num : " + Num);
        System.out.println("-----------------------------------------------------------");

        // replace() -> it change the oldValue to the newValue
        System.out.println("Num : " + Num);

        Num.replace(2, "two", "Two");
        System.out.println("updated Num : " + Num);
        System.out.println("-----------------------------------------------------------");

        // keySet() -> it return the list of the set of key
        Set<Integer> keyset = Num.keySet();
        System.out.println("using keySet() method to obtain the list of key...");
        System.out.println("list of key set : " + keyset); 
        System.out.println("-----------------------------------------------------------");

        // Values() -> it return the list of the  set of values
        Collection<String> value_collection = Num.values();
        System.out.println("using Values() method to obtain the list of values...");
        System.out.println("list of values set : " + value_collection); 
        System.out.println("-----------------------------------------------------------");

        // entrySet() -> get all rentries form map
        Set<Map.Entry<Integer , String>> enteySet = Num.entrySet();
        System.out.println("total entry set : " + enteySet);
        System.out.println("-----------------------------------------------------------");

        // iterating of a map
        Map<Integer , String> map = new TreeMap<>();
        map.put(1 , "one");
        map.put(2 , "two");
        map.put(3 , "three");
        map.put(4 , "four");
        map.put(5 , "five");
        map.put(6 , "six");
        map.put(7 , "seven");
        map.put(8 , "eight");
        map.put(9 , "nine");
        map.put(10 , "ten");

        for (Map.Entry<Integer , String> entry : map.entrySet()) {
                System.out.println("key : " + entry.getKey() + " , value : " + entry.getValue());
        }
          System.out.println("-----------------------------------------------------------");

    }
}