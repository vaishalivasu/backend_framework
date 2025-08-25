 package com.ninza.hrm.api.employeeTest;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.dataSimulation.genericUtilities.BaseApiClass;
import com.dataSimulation.genericUtilities.IEndpoints;

import PojoClasses.EmployeePojo;
import PojoClasses.ProjectPojo;

public class EmployeeTest extends BaseApiClass {
	

	@Test
	public void addEmployeeTest() throws Throwable {
		
		String projectName = "Suravi_"+jLib.getRandomNumber();
		String userName = "Suravi"+jLib.getRandomNumber(); 
		ProjectPojo p = new ProjectPojo(projectName, "jasmine_"+jLib.getRandomNumber(), "created", 0);
		
		given().spec(specReqObj).body(p)
		.when().post(IEndpoints.ADD_PROJ)
		
		.then().spec(specResObj).log().all();
				
		//add an employee to the project
		
		EmployeePojo ep = new EmployeePojo("dev", "12/12/2012", "suravi@gmail.com", userName, 20,"9876543101", projectName, "ROLE_EMPLOYEE", userName);
		
		given().spec(specReqObj).body(ep)
		.when().post(IEndpoints.ADDEmp)
		.then().assertThat()
		.statusCode(201).and().time(Matchers.lessThan(3000l)).spec(specResObj).log().all();
		
	    boolean flag = dbLib.executeQueryVerifyAndGetData("select * from employee", 11, userName);
		Assert.assertTrue(flag, "Employee in DB is not verified");
	}
	
	@Test
	public void addEmployeeWithoutEmailTest() throws Throwable {

		String projectName = "Suravi_"+jLib.getRandomNumber();
		String userName = "Suravi"+jLib.getRandomNumber(); 
		ProjectPojo p = new ProjectPojo(projectName, "jasmine_"+jLib.getRandomNumber(), "created", 0);
		
		given().spec(specReqObj).body(p)
		.when().post(IEndpoints.ADD_PROJ)
		
		.then().spec(specResObj).log().all();
		
		
		//add an employee to the project
		
		EmployeePojo ep = new EmployeePojo("dev", "12/12/2012", "", "Suravi"+jLib.getRandomNumber(), 20,"9876543101", projectName, "ROLE_EMPLOYEE", userName);
		
		given().spec(specReqObj).body(ep)
		.when().post(IEndpoints.ADDEmp)
		.then().assertThat()
		.statusCode(500).spec(specResObj).log().all();
	
		
	}
	
	
}
