package com.dataSimulation.genericUtilities;

import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import static io.restassured.RestAssured.*;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class BaseApiClass {
	public  JavaUtility jLib = new JavaUtility();
	public  FileUtility fLib = new FileUtility();
	public  DataBaseUtility dbLib = new DataBaseUtility();
	public static RequestSpecification specReqObj;
	public static ResponseSpecification specResObj;

	@BeforeSuite
	public void configBS() throws Throwable {
		dbLib.getDbConnection();
		System.out.println("====connectToDB======");
		RequestSpecBuilder builder = new RequestSpecBuilder();
		builder.setBaseUri(fLib.getDataFromPropertyFile("BASEUri"));
		builder.setContentType(ContentType.JSON);
		//builder.setAuth(basic("username", "password"));
		//builder.addHeader("", "");
		specReqObj = builder.build();

		ResponseSpecBuilder resBuilder = new ResponseSpecBuilder();
		resBuilder.expectContentType(ContentType.JSON);
		specResObj = resBuilder.build();
	}

	@AfterSuite
	public void configAS() throws SQLException {
		dbLib.closeDbConnection();
		System.out.println("=====DisconnectToDB======");
	}
}
