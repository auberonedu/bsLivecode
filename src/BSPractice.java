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
        //low pointer = 0
        int low = 0;
        //high pointer = item.size - 1
        int high = items.size() - 1;

        // while low <= high
        while(low <= high) {
            // mid_idx = low + (high - low) / 2
            int midIndex = low + (high - low) / 2;
            // mid_item = items[midIndex]
            T midItem = items.get(midIndex);
            // mid_item == toFind: return true
            if (midItem.equals(toFind)) {
                return true;
            }
            // if mid_item < toFind:
            if (midItem.compareTo(toFind) < 0) {
                // low = mid_idx + 1
                low = midIndex + 1;
            } else {
                // else: high = mid_idx - 1
                high = midIndex - 1;
            }
        }
        //return false
        return false;
        
    }
} 