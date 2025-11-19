import java.util.ArrayList;
import java.util.List;

public class BSPractice {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(3);
        nums.add(4);
        nums.add(5);

        int target = 5;

        System.out.println(insertLocation(nums, target));
    }

    public static int insertLocation(List<Integer> data, int target)
    {
        int low = 0;
        int high = data.size();

        int mid;

        while(low < high)
        {
            int distance = high - low;
            mid = low + distance / 2;

            int item = data.get(mid);
            if(target == item){
                return mid;
            }
            else if(target < item)
            {
                high = mid;
            }
            else
            {
                low = mid + 1;
            }
        }

        return low;
    }
}