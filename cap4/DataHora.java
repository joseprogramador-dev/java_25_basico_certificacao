import java.time.*;
public class DataHora {
    void main() {
      IO.println(LocalTime.now());
      IO.println(LocalDate.now());
      IO.println(LocalDateTime.now());     
      IO.println(ZonedDateTime.now());
      
      LocalTime lt= new LocalTime();
    }
}
 
