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
        // high = items.size() - 1

        // while low <= high
        //   mid_index = low + ((high - low) / 2)
        //   (if greater than Integer.MAX_INT + 1, overflows integer, goes back down to neg #)
        //   (doing low + (high - low) / 2 helps avoid this overflow by moving towards center)
        //   mid_item = items[mid_index]
        //   if (mid_item == toFind: return True)
        //   if (mid_item < toFind: 
        //      low = mid_index + 1)
        //   else:
        //      high = mid_index - 1
        // return false

        // def variables
        int low = 0;
        int high = items.size() - 1;

        // initialize while loop
        while (low <= high) {

            // set mid_index, mid_item
            int mid_index = low + ((high - low) + 2);
            T mid_item = items.get(mid_index);

            // check if mid item is toFind
            if (mid_item.equals(toFind)) return true;

            // check lesser than and greater than
            if (mid_item.compareTo(toFind) == -1) {
                low = mid_index + 1;
            } else {
                high = mid_index - 1;
            }

        }

        // return false if low is higher than high
        return false;
    }
}