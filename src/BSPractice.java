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
        //shift the largest and smallest boundaries, using a while loop to narrow down the results
        int largest = items.size() - 1;
        int smallest = 0;
        int current;
        T result;
        while(largest >= smallest){
            current = smallest + ((largest - smallest) / 2);
            result = items.get(current);
            if(result.compareTo(toFind) == 0) return true;
            if(result.compareTo(toFind) < 0){
                smallest = current + 1;
            }
            else{
                largest = current - 1;
            }
        }
        return false;
    }

    public static <T extends Comparable<T>> boolean mattContains(List<T> items, T toFind) {
        //shift the largest and smallest boundaries, using a while loop to narrow down the results
        int largest = items.size() - 1;
        int smallest = 0;
        int current;
        int result;
        while(largest >= smallest){
            current = smallest + ((largest - smallest) / 2);
            result = toFind.compareTo(items.get(current));
            if(result == 0) return true;
            if(result < 0){
                //System.out.println("Hit a result lower than toFind: " + current + ", " + largest + ", " + smallest);
                smallest = current + 1;
            }
            if(result > 0){
                //System.out.println("Hit a result higher than toFind!");
                largest = current - 1;
            }
        }
        return false;
    }
}