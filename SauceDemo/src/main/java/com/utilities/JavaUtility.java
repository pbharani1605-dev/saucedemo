package com.utilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber()
	{
		Random random=new Random();
		int randomcount = random.nextInt(1000);
		return randomcount;
		
	}
	public String getSystemDateDDMMYYYY(){
		Date date=new Date();
		SimpleDateFormat sim=new SimpleDateFormat("dd-MM-YYYY");
		String currentdate = sim.format(date);
		return currentdate;
		
	}
public String getRequiredDateDDMMYYYY(int day)
{
	//Date date=new Date();
	SimpleDateFormat sim=new SimpleDateFormat("dd-MM-YYYY");
	Calendar cal=Calendar.getInstance();
	cal.add(Calendar.DAY_OF_MONTH, day);
	String requiredDate = sim.format(cal.getTime());
	return requiredDate;
}

}
