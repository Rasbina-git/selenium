package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {

	public int getRandomNumber()
	{
		Random random=new Random();
		int randomcount=random.nextInt(1000);
		return randomcount;
		
	}
	public String getCurrentDate()
	{
		Date date= new Date();
		SimpleDateFormat sim=new SimpleDateFormat("MM-dd-yyyy");
		String currentDate=sim.format(date);
		return currentDate;
	}
	public String getExpectedDate() 
	{
		Date date= new Date();
		SimpleDateFormat sim=new SimpleDateFormat("MM-dd-yyyy");
		sim.format(date);
		Calendar cal=sim.getCalendar();
		cal.add(cal.DAY_OF_MONTH,30);
		String expecteddate=sim.format(cal.getTime());
		return expecteddate;
		
	}
	
	public char randomAlphabets() 
	{ 
		char letter; 
		Random rand = new Random(); 
		if (rand.nextBoolean()) 
		{ 
			letter = (char) ('a' + rand.nextInt(26)); } 
		else { 
			letter = (char) ('A' + rand.nextInt(26)); 
			}
		return letter;
		} 
}
