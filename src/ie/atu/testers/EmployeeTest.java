package ie.atu.testers;

import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import ie.atu.hotel.Date;
import ie.atu.hotel.Employee;
import ie.atu.hotel.Name;

public class EmployeeTest {
	private Employee e1;
	
	@Before
	public void setUp() throws Exception {
		e1=new Employee(new Name("Ms","Lisa","Simpson"), 
				"086 0987653",new Date(20,12,1992), 
				new Date(1,1,2020),44000); 
	}

	@Test
	public void testCalculateBonus() {
		// Test 1
		assertTrue(e1.calculateBonus()==2200.00);
		// Test 2
		e1.setSalary(60000.00);
		assertTrue(e1.calculateBonus()==1200.00);
		
	}

}
