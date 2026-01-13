package com.dataSimulation.genericUtilities;

import java.util.List;

import com.jayway.jsonpath.JsonPath;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class JsonUtils {
	
	/**
	 * get the jsondata based on json complex xpath
	 * @param res
	 * @param jsonXpath
	 * @return
	 */
	
	FileUtility fLib = new FileUtility();
	
//	public Object getDataFromJsonPath(Response res, String jsonpath) {
//		Object js = res.jsonPath().get(jsonpath);
//		return js;
//	}
	
	public String getDataOnJsonPath(Response res, String jsonXpath) {
		List<Object> list = JsonPath.read(res.asString(), jsonXpath);
		return list.get(0).toString();
	}
	
	/**
	 * get the xmldata based on xml complex xpath
	 * @param res
	 * @param xmlXpath
	 * @return
	 */
	
	public String getDataOnXpath(Response res, String xmlXpath) {
		return res.xmlPath().get(xmlXpath);
	}
	
	/**
	 * verify the data in jsonbody based on jsonpath
	 * @param res
	 * @param jsonXpath
	 * @param expectedData
	 * @return
	 */
	public boolean verifyDataOnJsonPath(Response res, String jsonXpath, String expectedData) {
		List<String> list=JsonPath.read(res.asString(), jsonXpath);
		boolean flag = false;
		for(Object str : list) {
			if(str.equals(expectedData)) {
				System.out.println(expectedData + " is available == PASS");
				flag = true;
			}
		}
		if(flag == false) {
			System.out.println(expectedData + "is not available== FAIL");
		}
		return flag;
	}
	
	public String getAccessToken() throws Throwable {
		 Response res = given() 
				 .formParam("client_id", fLib.getDataFromPropertyFile("ClientID"))
				 .formParam("client_secret", fLib.getDataFromPropertyFile("ClientSecret"))
				 .formParam("grant_type", "client_credentials")
				 .when().post("");
				 //capture data from the response
		 String token =res.jsonPath().get("access_token");
		 return token;
	}
}
