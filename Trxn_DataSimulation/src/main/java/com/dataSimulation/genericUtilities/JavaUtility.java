package com.dataSimulation.genericUtilities;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	/**
	 * get the random number , in the range of 0-5000
	 * @return
	 */
	public int getRandomNumber() {
		Random ran = new Random();
		int randomNumber=ran.nextInt(5000);
		return randomNumber;
	}
	
	/**
	 * get the system date based on YYYY-DD-MM format
	 * @return
	 */
	public String getSystemDateYYYYDDMM() {
		Date dateObj=new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		String date = sdf.format(dateObj);
		return date;
	}
	
	public String getRequiredDateYYYYDDMM(int days) {
		Date currentDate =new Date();
		SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = s.getCalendar();
		cal.setTime(currentDate);
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate = s.format(cal.getTime());
		return reqDate;
	}
}
