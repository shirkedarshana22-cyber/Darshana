package Com.demowebshop.generic_Utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.UUID;

public class Java_Utility {
	//timestamp
	public String getTimeStamp()
	{
		DateTimeFormatter formatte=DateTimeFormatter.ofPattern("yyyy-mm-dd_HH-mm-ss");
		return LocalDateTime.now().format(formatte);
	}
	//generate random number
	public int getRandomNumber(int boundary)
	{
		Random random=new Random();
		return random.nextInt(boundary);
	}
	//Generate Unique value
	public String getUniqueValue()
	{
		return UUID.randomUUID().toString();
	}
}
