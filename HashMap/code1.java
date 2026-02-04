import java.util.HashMap;
class Code1{
    public static void main(String args[]){
            //  Country  population 
        HashMap<String , Integer> map = new HashMap<>();

        //insertion operation
        map.put("India", 120);
        map.put("China",100);
        map.put("US",50);

        System.out.println(map);

        //search
        // if(map.containsKey("India")){
        //     System.out.println("key is present in the map");
        // }else{
        //     System.out.println("key is not present in the map");
        // }

        System.out.println(map.get("India"));

        // map.remove("India");
        // map.remove("indoneshiya"); // if key is not present then it will do nothing

        // map.clear();

        //  HashMap<Integer, String> map2 =  (HashMap<Integer, String>) map.clone();

        //  System.out.println(map2);
        //  System.out.print(map);

        System.out.println(map.containsKey("India"));

        System.out.println(map.containsValue(100));
    }
}