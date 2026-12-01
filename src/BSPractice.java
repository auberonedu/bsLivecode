import java.util.ArrayList;
import java.util.List;

public class BSPractice {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(3, 4, 4, 7, 9, 10, 15));

        System.out.println("-----Should all be true-----");
        System.out.println(contains(nums, 3));
        System.out.println(contains(nums, 4));
        System.out.println(contains(nums, 7));
        System.out.println(contains(nums, 9));
        System.out.println(contains(nums, 10));
        System.out.println(contains(nums, 15));
        System.out.println("-----Should all be false-----");
        System.out.println(contains(nums, 1));
        System.out.println(contains(nums, 2));
        System.out.println(contains(nums, 5));
        System.out.println(contains(nums, 8));
        System.out.println(contains(nums, 12));
        System.out.println(contains(nums, 16));
        System.out.println(contains(nums, 16));
        
    }

    // Precondition: items must be sorted
    // Must run in O(log(n)) time where n = items.size()
    public static <T extends Comparable<T>> boolean contains(List<T> items, T toFind) {
        // lo = 0
        // hi = item size - 1

        // while lo. <= hi
        // mid = (low + hi) / 2
        //mid_item = items[mid_indx]
        // if mid_item equals toFind : return True
        // if mid_item < toFind: 
        //      low = mid_ix + 1
        //      else: 
        //         hi = mid_idx - 1
        //
        //      return false


        int lo = 0;
        int hi = items.size() - 1;
        // int compare

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2; 
            // int compare  =  compare mid to the target val
            // tofind val = 10 , mid index = 5 which val is 10 so 
            //val of index compare to toFind val 
            // 10.compareto(10) --> return true
            int compare = items.get(mid).compareTo(toFind); 
            // compare == 0 return true;
            if (compare == 0) {
                return true;
            // lo = mid + 1
            } else if (compare < 0) {
                lo = mid + 1; 
            // hi = mid - 1 
            } else {
                hi = mid - 1;   
            }
        }
        return false;
    }
}