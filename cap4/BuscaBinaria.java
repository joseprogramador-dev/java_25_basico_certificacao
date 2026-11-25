import java.util.Arrays;
public class BuscaBinaria{
  void main(){ 
     int[] nums={1,9,2,8,4,7,5,6};
     String[] nomes={"bruno","Ana","Beatriz","maria","tiago","10","9","100"};
     Arrays.sort(nums);
     Arrays.sort(nomes);
     
     IO.println(Arrays.toString(nums));
     IO.println(Arrays.binarySearch(nums,5));
     IO.println(Arrays.binarySearch(nums,0));
     IO.println(Arrays.binarySearch(nums,3));
     IO.println();
     IO.println(Arrays.toString(nomes));
     IO.println(Arrays.binarySearch(nomes,"maria"));
     
     
    
  }
}

