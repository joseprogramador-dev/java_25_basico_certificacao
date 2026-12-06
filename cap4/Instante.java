import java.time.*;
public class Instante{
  void main(){ 
    ZoneId zoneUs = ZoneId.of("US/Eastern");
    ZoneId zoneSp= ZoneId.of("America/Sao_Paulo");
    
    LocalDateTime agora= LocalDateTime.now();
    ZonedDateTime zdt1= ZonedDateTime.of(agora,zoneSp );
    ZonedDateTime zdt2= ZonedDateTime.of(agora,zoneUs);
     
    IO.println(zdt1);
    IO.println(zdt1.toInstant());
    IO.println(Duration.between(zdt1.toInstant(), zdt2.toInstant()));
  }
}
