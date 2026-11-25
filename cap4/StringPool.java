public class StringPool{
  void main(){ 
    String str1= "teste";
    String str2= "teste";
    
    IO.println(str1==str2);
    str2= new String("teste");
    
    IO.println(str1==str2);
    str2="tes"+"te";    
    IO.println(str1==str2);
    
    IO.println("-------");
    str2="tes";
    str2+="te";
    IO.println(str2);
    IO.println(str1==str2);
    
    str2=" teste".trim();
    IO.println(str1==str2);
    
    str2= new String("teste").intern();
    IO.println(str1==str2);
    
    IO.println("-------");
    str2="tes";
    str2+="te";
    str2=str2.intern();
    IO.println(str1==str2);
  }
}
