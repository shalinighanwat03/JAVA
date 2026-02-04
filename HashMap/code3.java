import java.util.*;

public class code3 {
    public static void main(String []args){

        HashMap<String , Integer> map = new HashMap<>();

        //insertion operation (put)
        map.put("History", 87);
        map.put("Maths",99);
        map.put("Science",80);
        map.put("Hindi",92);

        //get data from hashmap
        System.out.println(map);   //{Maths=99, Science=80, Hindi=92, History=87}

        //get key from hashmap
        System.out.println(map.get("Hindi"));   //92
        System.out.println(map.get("maths"));   //null

        //check map has kry present or not (return boolean value)
        System.out.println("Key present in map: " + map.containsKey("Histry"));    //false

        //check map contains value or not 
        System.out.println("Value present in map: " + map.containsValue(80));     //true

        //check map is empty or not
        System.out.println("the map is empty: " + map.isEmpty());   //false

        //remove pair from map  delete key-value pair
        map.remove("Hindi");
        System.out.println(map);   //{Maths=99, Science=80, History=87}

        //it returns number of entries
        System.out.println("size of map is: " + map.size());   //3

        //returns a set containing all the keys in the hashmap
        System.out.println("keys in map: " + map.keySet());     //[Maths, Science, History]

        //return values in this map
        System.out.println("values in map: " + map.values());   //[99, 80, 87]

        //
        System.out.println(map.entrySet());   //[Maths=99, Science=80, History=87]

        //access of key + value  entrySet()
        for(Map.Entry<String,Integer> e : map.entrySet()){
            System.out.println("Key: " + e.getKey() + " value: " + e.getValue());
        }
        /**
         * Key: Maths value: 99
           Key: Science value: 80
           Key: History value: 87
         */

    }
}
