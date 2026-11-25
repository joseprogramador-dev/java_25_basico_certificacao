import java.time.*;
public class OfDataHora {
    void main() {
     //B
      LocalTime lt1= LocalTime.of(15,10);
      LocalTime lt2= LocalTime.of(15,10,30);
      LocalTime lt3= LocalTime.of(15,10,30,500);
      
      LocalDate ld1= LocalDate.of(2026,10,15);
      LocalDate ld2= LocalDate.of(2026,Month.JULY,15);
      
      LocalDateTime ldt1= LocalDateTime.of(ld1,lt2);
      LocalDateTime ldt2= LocalDateTime.of(2026,5,10,13,15);
      LocalDateTime ldt3= LocalDateTime.of(2026,5,10,13,15,30);
      LocalDateTime ldt4= LocalDateTime.of(2026,5,10,13,15,30,500_000_000);
      
      LocalDateTime ldt5= LocalDateTime.of(2026,Month.JUNE,10,13,15);
      LocalDateTime ldt6= LocalDateTime.of(2026,Month.JUNE,10,13,15,30);
      LocalDateTime ldt7= LocalDateTime.of(2026,Month.JUNE ,10,13,15,30,500_000_000);
      
      ZoneId zi= ZoneId.of("America/Sao_Paulo");
      ZonedDateTime zdt1= ZonedDateTime.of(ldt7, zi);
      ZonedDateTime zdt2= ZonedDateTime.of(ld2,lt2, zi);
      ZonedDateTime zdt3= ZonedDateTime.of(2026,12,10,12,10,30,500_000_000, zi);
      
      IO.println(lt1);
      IO.println(lt2);
      IO.println(lt3);
      IO.println("------");
      IO.println(ld1);
      IO.println(ld2);
      IO.println("------");
      IO.println(ldt1);
      IO.println(ldt2);
      IO.println(ldt3);
      IO.println(ldt4);
      IO.println(ldt5);
      IO.println(ldt6);
      IO.println(ldt7);
      IO.println("------");
      IO.println(zdt1);
      IO.println(zdt2);
      IO.println(zdt3);
    }
}
 
