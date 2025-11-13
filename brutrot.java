import java.util.*;
public  class brutrot {
    
    public static void main(String[] args) {

        Scanner scan =new Scanner(System.in);
        int[] nums={1,2,3,4,5,6,7};
      
        System.out.println("how many right position shift");
        int k=scan.nextInt();
 
         rotate(nums, k);
           for(int i=0;i<nums.length;i++)
           {
            System.out.println(nums[i]);
           }  
    }


 public static void rotate(int[] nums,int k)
      {
          int n=nums.length;
          k=k%n;

          reverse(nums,0,n-1);
          reverse(nums,0,k-1);
          reverse(nums,k,n-1);
      }
public static void reverse(int[] nums,int first,int last)
{

    while(first<last)
    {
        int temp=nums[first];

        nums[first++]=nums[last];
        nums[last--]=temp;
    }


}
}




///optimal approach i done