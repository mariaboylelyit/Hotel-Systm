package ie.atu.testers;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Before;
import org.junit.Test;

import ie.atu.hotel.Date;

public class DateTest {
	private Date d1;
	
	@Before
	public void setUp() throws Exception {
		d1=new Date();
	}

	@Test
	public void testDate() {
		// Check d1’s day is 1 
		assertEquals(1, d1.getDay()); 
		// Check d1’s month is 1, if it is not display appropriate message 
		assertEquals("Month should be 1.", 1, d1.getMonth()); 
		// Check d1’s year is 1900, if it is not display appropriate message 
		assertEquals("Year should be 1900.", 1900, d1.getYear());  
	}

	@Test
	public void testDateIntIntInt() {
		d1=new Date(3,12,2026);
		
		// Check d1’s day is 3 
		assertEquals(3, d1.getDay()); 
		// Check d1’s month is 12, if it is not display appropriate message 
		assertEquals("Month should be 12.", 12, d1.getMonth()); 
		// Check d1’s year is 1900, if it is not display appropriate message 
		assertEquals("Year should be 2026.", 2026, d1.getYear());  
	}
	
	@Test(expected = IllegalArgumentException.class)
	public void testDateIntIntIntForException() {
		d1=new Date(33,12,2020);		
	}

	@Test
	public void testToString() {
		assertEquals("Expected 1/1/1900.","1/1/1900",d1.toString());
	}

	@Test
	public void testSetDay() {
		d1.setDay(15);                 // change the day 
		assertEquals(15,d1.getDay());  // test to check it worked 
	}
	@Test(expected = IllegalArgumentException.class)
	public void testSetDayForException() {
		d1.setDay(35);    // setDay() to invalid day 
	}

	@Test
	public void testSetMonth() {
		d1.setMonth(12);
		assertTrue("Expected 12 for Month.",12==d1.getMonth());
	}
	@Test(expected = IllegalArgumentException.class)
	public void testSetMonthForException() {
		d1.setMonth(13);
	}

	@Test
	public void testSetYear() {
		d1.setYear(2026);
		assertTrue("Expected 2026 for Year.",2026==d1.getYear());
	}
	@Test(expected = IllegalArgumentException.class)
	public void testSetYearForException() {
		d1.setYear(1800);
	}	
}
