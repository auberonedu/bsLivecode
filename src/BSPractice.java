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
        // low = 0
        // high = size - 1
        // while (low <= high)
        // mid_index = low + ((high - low) / 2)
        // mid_item = items[mid_index]
        // if (mid_item equals toFind) return true
        // if (mid_item < toFind):
        //      low goes up to mid_item + 1
        // else:
        //      high goes down to mid_item - 1
        // return false

        int low = 0;
        int high = items.size() - 1;
        while (low <= high) {
            int midIndex = low + (high - low) / 2;
            T midItem = items.get(midIndex);

            if (midItem.equals(toFind)) {
                return true;
            } else if (midItem.compareTo(toFind) < 0) {
                low = midIndex + 1;
            } else {
                high = midIndex - 1;
            }
        }

        return false;
    }
}