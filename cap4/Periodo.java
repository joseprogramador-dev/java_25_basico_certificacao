import java.time.*;
public class Periodo{
  void main(){ 
    LocalDate inicio= LocalDate.of(2026,1,31);
    LocalDate fim= LocalDate.of(2026,5,16);
    LocalTime time= LocalTime.of(15,30);
        
    IO.println(inicio.plus(Period.ofMonths(1)));
    IO.println(inicio.plusMonths(1));
    IO.println(inicio.minus(Period.ofDays(5)));
    IO.println(inicio.minusDays(5));
    IO.println("-------");
    IO.println(Period.ofYears(2));
    IO.println(Period.ofMonths(5));
    IO.println(Period.ofDays(15));
    IO.println(Period.ofWeeks(2));
    IO.println(Period.of(2,3,5));
    IO.println("-------");
    IO.println(Period.parse("P4Y5M16D"));
    IO.println("-------");
    Period p= Period.between(inicio, fim);
    IO.println(p);
    IO.println(p.getDays());
    IO.println(p.getMonths());
    IO.println(p.getYears());
    IO.println(time.plus(Period.ofDays(15)));
  }
}
