import java.util.Arrays;
public class ComparaArray{
  void main(){ 
     int[] nums1={1,2,3,4,5};
     int[] nums2={1,2,3,4,5,};
     int[] nums3=null;
     int[] nums4=null;
     
     IO.println(nums1.equals(nums2));
     IO.println(nums1==nums2);
     IO.println(Arrays.equals(nums1, nums2));
     IO.println(Arrays.equals(nums1, nums3));
     IO.println(Arrays.equals(nums4, nums3));
    
  }
}

