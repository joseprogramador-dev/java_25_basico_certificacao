import java.util.Arrays;
public class ComparaComMismatch{
  void main(){ 
     int[] nums1={1,2,3,4,4};
     int[] nums2={1,2,3,4,5}; 
     int[] nums3=null;
     int[] nums4={};
     int[] nums5={1,2,3,4,5,6}; 
     
     String nomes1[] ={"A",null,"C"};
     String nomes2[] ={"A","B","C"};
     
     IO.println(Arrays.mismatch(nums1, nums2));
     //IO.println(Arrays.mismatch(nums1, nums3));
     IO.println(Arrays.mismatch(nums1, nums4));
     IO.println(Arrays.mismatch(nums2, nums5));
     IO.println("-----");
     IO.println(Arrays.mismatch(nomes1, nomes2));
  }
}

