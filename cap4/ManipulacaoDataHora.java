import java.time.*;
public class ManipulacaoDataHora{
  void main(){ 
    LocalDate hoje= LocalDate.of(2026,11,30);
    LocalDate bissexto=LocalDate.of(2024,2,29);
    LocalDate janeiro=LocalDate.of(2026,1,31);
    LocalTime hora=LocalTime.of(15,30);  
    var novaYork = ZoneId.of("America/New_York");
    var antes = ZonedDateTime.of(2026, 3, 8, 1, 30, 0, 0, novaYork);
    var depois= antes.plusHours(1);

    IO.println(hoje.plusDays(5));
    IO.println(hoje.minusDays(7));
    IO.println(janeiro.plusMonths(1));
    IO.println(janeiro.plusMonths(2));
    IO.println(bissexto.withYear(2025));
    IO.println(bissexto.withYear(2025).withDayOfYear(300));
    IO.println("----");
    IO.println(hora.plusHours(1).plusMinutes(2));
    IO.println("----");
    IO.println(antes);
    IO.println(depois);
    
  }
}
