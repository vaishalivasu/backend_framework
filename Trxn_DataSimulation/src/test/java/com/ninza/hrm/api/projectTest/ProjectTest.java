package com.ninza.hrm.api.projectTest;

import static io.restassured.RestAssured.given;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.dataSimulation.genericUtilities.BaseApiClass;
import com.dataSimulation.genericUtilities.IEndpoints;

import PojoClasses.ProjectPojo;
import io.restassured.response.Response;

public class ProjectTest extends BaseApiClass {

	
	String projectName;
	ProjectPojo p ;
	@Test
	public void addsingleProjectWithCreatedTest() throws Throwable {
		
		 String ExpectedMsg = "Successfully Added";
		  projectName =  "Jasmine_" + jLib.getRandomNumber();
		
		 p = new ProjectPojo("Suravi",projectName, "Created", 0);
		 
		//verify the projectName in API layer
		
		 Response res = given().spec(specReqObj).body(p).log().all().when().post(IEndpoints.ADD_PROJ);
		res.then().log().all().assertThat().statusCode(201)
		.time(Matchers.lessThan(3000l)).spec(specResObj).log().all();
		
		String actualMsg = res.jsonPath().get("msg");
		Assert.assertEquals(actualMsg, ExpectedMsg);
		
		boolean flag = dbLib.executeQueryVerifyAndGetData("select * from project", 4, projectName);
		Assert.assertTrue(flag, "Project in DB is not verified");
	}
	
	@Test(dependsOnMethods = "addsingleProjectWithCreatedTest")
	public void createDuplicateProjectTest() throws Throwable {

		given().spec(specReqObj).body(p)
		.when().post(IEndpoints.ADD_PROJ)
		.then().assertThat().statusCode(409).spec(specResObj).log().all();
	}
	
}
