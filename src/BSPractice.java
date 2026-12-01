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
    int lowNum = 0;
    int highNum = items.size() - 1;

    while (lowNum <= highNum) {
        int midNum = lowNum + (highNum - lowNum) / 2;
        T midItem = items.get(midNum);
        int comparison = midItem.compareTo(toFind);

        if (comparison == 0) {
            return midItem.equals(toFind);   
        }
        if (comparison < 0) lowNum = midNum + 1;
        else highNum = midNum - 1;
    }
    return false;
}