package Practice;


public class Demo {

	public static void main(String[] args) {
		int nums[] = {5,7,9,11,13};
		int targetnum = 11;
		
		int result = LinearSearch(nums, targetnum);
	
        if(result != -1) {
        	System.out.println("Element found at Index: " + result);
        }else {
        	System.out.println("Element not found");
        }
	}

	private static int LinearSearch(int[] nums, int targetnum) {
		for(int i=0;i<nums.length;i++) {
			if(nums[i] == targetnum);
			return i;
		}
		return -1;
	}
}