//EntrySet
import java.util.*;

public class code2 {
    
    public static void main(String[]args){

        HashMap<String , Integer> map = new HashMap<>();

        //insertion operation (put)
        map.put("Shalini" , 22);
        map.put("Arati" , 21);
        map.put("Sambodhi" , 22);
        map.put("Pooja", 22);
 
        System.out.println("Name and Age map: " + map);   //Name and Age map: {Shalini=22, Arati=21, Pooja=22, Sambodhi=22}

        //EntrySet
        for(Map.Entry<String , Integer> e : map.entrySet()){
            System.out.println(e.getKey() + " : " + e.getValue());
        }
        System.out.println(map);
    }
}
