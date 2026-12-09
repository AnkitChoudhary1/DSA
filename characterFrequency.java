import java.util.HashMap;

public class characterFrequency {
    public static void main(String[] args) {
        System.out.println("Try clicking the Run button.");
        String name ="programing";
        HashMap<Character,Integer> hm = new HashMap<>();

        for(int i=0; i<name.length(); i++){
          Character ch = name.charAt(i);
          // if(hm.containsKey(ch)){
          //   hm.put(ch, hm.get(ch)+1);
          // }
          // else {
          //   hm.put(ch, 1);
          // }
          hm.put(ch, hm.getOrDefault(ch,0)+1);
        }
        System.out.println(hm);

    }
    
}
