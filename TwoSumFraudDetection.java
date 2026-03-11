import java.util.*;

public class TwoSumFraudDetection {

    public List<int[]> findTwoSum(int[] transactions, int target) {

        Map<Integer,Integer> map = new HashMap<>();

        List<int[]> result = new ArrayList<>();

        for(int i=0;i<transactions.length;i++){

            int complement = target - transactions[i];

            if(map.containsKey(complement))
                result.add(new int[]{map.get(complement), i});

            map.put(transactions[i],i);
        }

        return result;
    }
}