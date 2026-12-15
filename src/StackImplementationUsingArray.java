public class StackImplementationUsingArray {
    static int top = -1;
    public static void push(int x,int[] nums) {
        int n = nums.length;
        if(top >= 10) {
            System.out.println("Array is full");
        }
        top = top + 1;
        nums[top] = x;
    }

    public static int top(int[] nums){
        if (top == -1) return -1;
        return nums[top];
    }

    public static void pop() {
        if(top == -1) {
            System.out.println("Empty");
        }
        top = top - 1;
    }

    public static int size() {
        return top + 1;
    }


    public static void main(String[] args) {
        int[] nums = new int[10];
        push(11,nums);
        push(23,nums);
        pop();
        System.out.println(top(nums));
        push(2,nums);
        push(5,nums);
        //pop();
        System.out.println(top(nums));
        System.out.println(size());
    }
}
