import java.time.*;
public class ConversaoDataHora{
  void main(){ 
    ZoneId zi=ZoneId.of("America/Sao_Paulo");
    LocalDate hoje= LocalDate.of(2026,12,1);
    LocalTime agora= LocalTime.of(10,15);
    IO.println(hoje.atStartOfDay());
    IO.println(hoje.atTime(13,30));
    IO.println(hoje.atTime(13,30,15));
    IO.println(hoje.atTime(13,30,17,500_000_000));
    IO.println(hoje.atTime(agora));
    IO.println("-----");
    IO.println(agora.atDate(hoje));
    IO.println("-----");
    IO.println(agora.atDate(hoje).atZone(zi));
    
    
  }
}
