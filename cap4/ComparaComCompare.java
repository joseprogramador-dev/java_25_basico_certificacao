import java.util.Arrays;
public class ComparaComCompare{
  void main(){ 
     int[] nums1={1,2,3,4};
     int[] nums2={1,2,3,4,5}; 
     int[] nums3=null;
     int[] nums4=null;
     
     String[] nomes1={"A","b","C"};
     String[] nomes2={"A","B","C"};
     
     boolean[] testes1={true, false, true};
     boolean[] testes2={true, true, true};
     
     IO.println(Arrays.compare(nums1, nums2));
     IO.println(Arrays.compare(nums1,nums3));
     IO.println(Arrays.compare(nums4,nums3));
     IO.println("-----");
     IO.println(Arrays.compare(nomes1,nomes2));
     IO.println("-----");
     IO.println(Arrays.compare(testes1,testes2));
     
  }
}

