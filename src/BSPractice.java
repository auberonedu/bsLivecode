import java.util.ArrayList;
import java.util.List;

public class BSPractice {
    public static void main(String[] args) {
        List<Integer> numList = new ArrayList<>();
        numList.add(2);
        numList.add(4);
        numList.add(4);
        numList.add(5);
        numList.add(8);
        numList.add(9);
        numList.add(22);

        int toInsert = -100;

        // should print: 4
        System.out.println(insertLocation(numList, toInsert));
    }

    // returns the location of where toInsert would need to be placed
    // to maintain sorted order
    // precondition (assumption): data is sorted
    public static int insertLocation(List<Integer> data, int toInsert) {
        int low = 0;
        int high = data.size(); // overall size in case it's actually bigger than that.
        int mid;
        
        while (low < high) {
            int distance = high - low;
            mid = low + distance / 2;

            int itemIndexOfMid = data.get(mid);

            if (toInsert == itemIndexOfMid) {
                // found
                return mid;
            } else if (toInsert < itemIndexOfMid) {
                // less
                high = mid;
            } else {
                // greater
                low = mid + 1;
            }
        }

        return low; // crossed over
    }
}