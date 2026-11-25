import java.math.BigInteger;
import java.math.BigDecimal;

public class NumeroGrande {
    void main() {
      BigInteger bi= new BigInteger("100");
      bi=bi.add(new BigInteger("50"));
      
      
      BigInteger bi2= new BigInteger("199")
        .add(BigInteger.valueOf(2))
        .subtract(BigInteger.ONE)
        .multiply(BigInteger.valueOf(2))
        .divide(new BigInteger("4"))
        .max(BigInteger.valueOf(155));
        
      BigInteger num= new BigInteger("12345123451234512345");
      
      double valor=64.1*100;
      BigDecimal bd= new BigDecimal("64.1").multiply(new BigDecimal("100"));
      
        
      
      IO.println(bi);
      IO.println(bi2);
      IO.println(num);
      IO.println(valor);
      IO.println(bd);
      
    }
}
 
