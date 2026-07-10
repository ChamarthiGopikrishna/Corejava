package features;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.Set;

public class DateTimeAPITest {
	public static void main(String[] args) {
		Date date=new Date();
		System.out.println(date);
		
		SimpleDateFormat sdf=new SimpleDateFormat("dd-MM-yyyy");
		String val=sdf.format(date);
		System.out.println(val);
		
		LocalDateTime idt=LocalDateTime.now();
		System.out.println(idt);
		
		LocalDate id=LocalDate.now();
		System.out.println(id);
		
		LocalTime it=LocalTime.now();
		System.out.println(it);
		
		//Set<String> set=ZoneId.getAvailableZoneIds();
	//set.stream().forEach(System.out::println);
		
		LocalDateTime zonetime=LocalDateTime.now(ZoneId.of("Asia/Kolkata"));
		System.out.println(zonetime);
		
		LocalDate id1=LocalDate.now();
		System.out.println(id1);
		
		LocalTime tm=LocalTime.now();
		System.out.println(tm);
	}

}
