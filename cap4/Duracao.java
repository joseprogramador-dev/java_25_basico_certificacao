import java.time.*;
import java.time.temporal.*;
public class Duracao{
  void main(){ 
    LocalTime inicio= LocalTime.of(10,15,10);
    LocalTime fim= LocalTime.of(15,30,5);
    LocalDateTime data= LocalDateTime.of(2026,12,5,15,30,5);
    
    IO.println(Duration.ofDays(2));
    IO.println(Duration.ofHours(5));
    IO.println(Duration.ofMinutes(15));
    IO.println(Duration.ofSeconds(45));
    IO.println(Duration.ofMillis(500));
    IO.println(Duration.ofNanos(5_0000));
    IO.println("--------");
    IO.println(Duration.of(2,ChronoUnit.DAYS));
    IO.println(Duration.of(5,ChronoUnit.HOURS));
    IO.println(Duration.of(15,ChronoUnit.MINUTES));
    IO.println(Duration.of(45,ChronoUnit.SECONDS));
    IO.println(Duration.of(500,ChronoUnit.MILLIS));
    IO.println(Duration.of(5_0000,ChronoUnit.NANOS));
    IO.println("--------");
    Duration d1=Duration.parse("PT21M");
    IO.println(d1);
    IO.println(inicio.plus(d1));
    IO.println(inicio.minus(d1));
    IO.println("--------");
    Duration d2=Duration.between(inicio, fim);
    IO.println(d2);
    IO.println("--------");
    IO.println(d2.toHours());
    IO.println(d2.toMinutes());
    IO.println(d2.toMinutesPart());
    IO.println(d2.toSeconds());   
    IO.println(d2.toMillis());   
    IO.println(d2.toNanos());
    
    IO.println(data.plus(Period.ofDays(1)));
    IO.println(data.plus(Duration.ofHours(5)));
    
    
    
    
    
    
  }
}
