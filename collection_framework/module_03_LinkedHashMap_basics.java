package collection_framework;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class module_03_LinkedHashMap_basics {
    public static void main(String[] args) {

        // =========================================================================
        // java map interface
        // map interface implement of Linked Hash Map
        // =========================================================================

        Map<String , String> mapping = new LinkedHashMap<>();

        System.out.println("=========================================================================");
        System.out.println("map interface method");
        System.out.println("map interface implement of Linked Hash Map");
        System.out.println("=========================================================================");

        // put method use to insert the key value pairs in the map interface
        mapping.put("In" , "India");
        mapping.put("In" , "India2"); // store latest value
        mapping.put("us" , "united states");
        mapping.put("en" , "England");
        mapping.put("es" , "Spain");

        System.out.println("map : " + mapping);
        System.out.println("---------------------------------------------------------");

        Map<String , String> table = new LinkedHashMap<>();

        table.put("br" , "Brazil");
        System.out.println("before using method (table) : " + table);

        // putAll method add the all key value pair present in the mapping into the table
        table.putAll(mapping);
        System.out.println("after using putAll method (table) : " + table);
        System.out.println("-----------------------------------------------------------");

        // deletion 
        System.out.println("before using remove method : " + table);
        table.remove("en");
        System.out.println("updated table (using remove method) : " + table);
        System.out.println("-----------------------------------------------------------");


        System.out.println("size of the table : " + table.size());
        System.out.println("-----------------------------------------------------------");

        //putIfPresent -> if K/V not presnt then it add 
        System.out.println("tabele : " + table);

        table.putIfAbsent("ch", "china");
        table.putIfAbsent("In", "india3");
        System.out.println("updated table : " + table);
        System.out.println("-----------------------------------------------------------");

        // get -> print the value crossponding to the key name
        System.out.println("value of ch : " + table.get("ch"));
        System.out.println("value of us : " + table.get("us"));
        System.out.println("value of In : " + table.get("In"));
        System.out.println("value of br : " + table.get("br"));

        System.out.println("-----------------------------------------------------------");

        // getOrDefault -> find the value of crossponding key 
        // if not found print the default value which provided into the method

        System.out.println("table : " + table);

        System.out.println("value of al : " + table.getOrDefault("al", "Alaska"));
        System.out.println("updated table : " + table);
        System.out.println("-----------------------------------------------------------");

        // containsKey() -> find key is present or not
        System.out.println("In is present : " + table.containsKey("In"));
        System.out.println("Rs is present : " + table.containsKey("Rs"));
        System.out.println("-----------------------------------------------------------");

        // containsValue() -> check the value is present
        System.out.println("(united states value) is present : " + table.containsValue("united states"));
        System.out.println("(united states of America) value is present : " + table.containsValue("united states of America "));
              System.out.println("-----------------------------------------------------------");

        // replace() -> replace the value of the particular key
        System.out.println("before using replace method : " + table);
        table.replace("In", "India");
        System.out.println("updated table : " + table);
        System.out.println("-----------------------------------------------------------");

        // replace() -> it change the oldValue to the newValue
        System.out.println("table : " + table);

        table.replace("In", "India", "Indonasia");
        System.out.println("updated table : " + table);
        System.out.println("-----------------------------------------------------------");

        // keySet() -> it return the list of the set of key
        Set<String> keyset = table.keySet();
        System.out.println("using keySet() method to obtain the list of key...");
        System.out.println("list of key set : " + keyset); 
        System.out.println("-----------------------------------------------------------");

        // Values() -> it return the list of the  set of values
        Collection<String> value_collection = table.values();
        System.out.println("using Values() method to obtain the list of values...");
        System.out.println("list of values set : " + value_collection); 
        System.out.println("-----------------------------------------------------------");

        // entrySet() -> get all rentries form map
        Set<Map.Entry<String , String>> enteySet = table.entrySet();
        System.out.println("total entry set : " + enteySet);
        System.out.println("-----------------------------------------------------------");

        // iterating of a map
        Map<Integer , String> map = new LinkedHashMap<>();
        map.put(1 , "one");
        map.put(2 , "two");
        map.put(3 , "three");
        map.put(4 , "four");
        map.put(5 , "five");

        for (Map.Entry<Integer , String> entry : map.entrySet()) {
                System.out.println("key : " + entry.getKey() + " , value : " + entry.getValue());
        }
          System.out.println("-----------------------------------------------------------");

    }  

}