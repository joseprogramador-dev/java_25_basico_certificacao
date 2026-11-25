public class ArrayPrimitivo{
  void main(){ 
    int nums1[]= new int[5];
    int nums2[]={1,2,3,4,6,};
    int nums3[]= new int[]{5,6,7,8,9,10,};
    int nums4[], nums5;
    nums4= new int[8];
    nums5= new int[7];
    
    for(int i=0;i<nums1.length;i++){
      IO.print(" "+nums1[i]);
    }
    IO.println();
    for(int i:nums2){
      IO.print(" "+i);
    }
    IO.println();
    for(int i:nums3){
      IO.print(" "+i);
    }
    IO.println();
  }
}

