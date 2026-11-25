import java.lang.Math;
public class MinimoMaximo {
    void main() {
      double min=Math.min(10L,15.0);
      IO.println(min);
      IO.println(Math.max(10,15));
      IO.println(Math.min(-7,4));
      IO.println(Math.max(10,Double.NaN));
      IO.println(Math.min(-0.0,0.0));
    }
}

