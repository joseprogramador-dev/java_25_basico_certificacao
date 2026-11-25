import java.util.Arrays;
public class OrdenaArray{
  void main(){ 
     int[] nums={1,9,2,8,4,7,5,6};
     String[] nomes={"bruno","Ana","Beatriz","ana","tiago","10","9","100"};
     for(int i:nums){
      IO.print(i+" ");
     }
     IO.println();
     Arrays.sort(nums);
     for(int i:nums){
      IO.print(i+" ");
     }
     IO.println();  
     IO.println(Arrays.toString(nums));
     IO.println(nums);
     IO.println("--------");
     IO.println(Arrays.toString(nomes));
     Arrays.sort(nomes);
     IO.println(Arrays.toString(nomes));
    
  }
}

