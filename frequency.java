
import java.util.*;


public class frequency {

    public static void main(String[] args) {
        int[] arr = {1,33,44,66,66};

        HashMap<Integer,Integer> freqMap =new HashMap<>();

      for(int num:arr)
      {
        freqMap.put(num,freqMap.getOrDefault(num, 0)+1);
      }

      for(int key:arr)
      {
        System.out.println(freqMap.get(key));
      }
    }
    
}
