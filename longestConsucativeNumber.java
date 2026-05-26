
import java.util.HashSet;


//     public static int longestConsecutive(int[] nums){
//         printArray(nums);
//         // array sorting using quick sort 
//           QuickSort(nums,0,nums.length-1);
//           printArray(nums);
//           int count = 1;
//           int maxcount = 1;
//           for(int i =0; i<nums.length-1; i++){
//            if(nums[i]+1 == nums[i+1]){
//             count++;
//             maxcount = Math.max(maxcount, count);
//            }
//            else if(nums[i] == nums[i+1]){
//             // count++;
//             continue;
//            }
//            else{
//             count =1;
//            }
//           }

        
// return maxcount;
//     }
//     public static void printArray(int[] nums){
//         for(int i=0;i<nums.length;i++){
//             System.out.print(nums[i]+" ");
//         }
//         System.out.println();
//     }
//     public static void QuickSort(int[] nums, int low,int high){
//       if(low<high){
//         int pi = partition(nums, low, high);
//         QuickSort(nums, low, pi-1);
//         QuickSort(nums, pi+1, high);
//       }

//     }
//     public static int partition(int[] nums, int low, int high){
//         int pivot = nums[low];
//         int i = low+1;
//         int j = high;
//         do { 
//             while(nums[i]<=pivot){
//                 i++;

//             }
//             while(nums[j] > pivot){
//                 j--;
//             }
//             if(i<j){
//                 int temp = nums[i];
//                 nums[i] = nums[j];
//                 nums[j] = temp;
//             }

            
//         } while (i<j);
//         int temp = nums[low];
//         nums[low] = nums[j];
//         nums[j] = temp;

//         return j;
//     }
//     public static void main(String[] args) {
//         int[] nums = {100, 4, 200, 1, 3, 2,3,3};
//         System.out.println(longestConsecutive(nums));
//     }
// }
// Second way to solve this probleam 



class longestConsucativeNumber {
    public static int longestConsecutive(int nums[]){
       HashSet<Integer> numset = new HashSet<>();
       for(int num:nums){
        numset.add(num);
       }
       int LongestSub = 1;
       for(int num:numset){
        if(numset.contains(num-1)){
            continue;
        }
        else{
            int currentNum = num;
            int currentSub = 1;
            while(numset.contains(currentNum+1)){
                currentNum++;
                currentSub++;
            }
            LongestSub = Math.max(LongestSub, currentSub); 
        }
       }


        return LongestSub;
    }
    public static void  main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2,3,3};
        System.out.println(longestConsecutive(nums));
    }
}