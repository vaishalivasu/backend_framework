package com.simulation.runner;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;

import com.dataSimulation.genericUtilities.ExcelUtility;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class RunnerClass {
	
	public static void main(String[] args) throws Throwable {
		//System.out.println(args[0]);
		
		String TRANSACTION_ID_VAR ="";
		String TRANSACTION_DATE_VAR ="";
		String TRANSACTION_AMOUNT_VAR="";
		String PAYER_PSP_VAR ="";
		String PAYEE_PSP_VAR ="";
		
		ExcelUtility eLib = new ExcelUtility();
		
		//ExcelUtility.path = "C:\\Users\\User\\Documents\\API_docs\\bank.xlsx";
		ExcelUtility.path = args[0];
		
		int rowCount = eLib.getRowCount("bank");
		
		for (int i = 1; i < rowCount; i++) {
			TRANSACTION_ID_VAR= "HDFC001002"+new Random().nextInt(10000);
			TRANSACTION_DATE_VAR=new SimpleDateFormat("dd-MM-yyyy").format(new Date());
			TRANSACTION_AMOUNT_VAR=eLib.getDataFromExcel("bank", i, 2);
			PAYER_PSP_VAR=eLib.getDataFromExcel("bank", i, 3);
			PAYEE_PSP_VAR=eLib.getDataFromExcel("bank", i, 4);
			
			eLib.setDataIntoExcel("bank", i, 0, TRANSACTION_ID_VAR );
			eLib.setDataIntoExcel("bank", i, 1, TRANSACTION_DATE_VAR);
			
			
			String reqBody = "{\"Transaction_ID\":\""+TRANSACTION_ID_VAR+"\","
					+ "\"Transaction_Mode\":\"ONLINE\",\"Transaction_Date\":\""+TRANSACTION_DATE_VAR+"\","
							+ "\"Transaction_Time\":\"11:01:28:930 \","
							+ "\"Transaction_Amount\":\""+TRANSACTION_AMOUNT_VAR+"\","
									+ "\"Transaction_Type\":\"Transfer\","
									+ "\"Description\":\"Payer to Payee transaction via online mode\","
									+ "\"Currency\":\"INR\",\"Location\":\"Mumbai Maharastra\","
									+ "\"Authorization_Code\":\"C123\",\"Merchant_Information\":\"Merchant Dharavi Mumbai\","
									+ "\"Batch_Number\":\"06545678\",\"Recurring_Indicator\":\"yes\","
									+ "\"Tax_Information\":\"GS34567S\",\"Risk_Assessment_Score\":\"199\","
									+ "\"Promotion_Coupon_Code\":\"CH123\",\"Exchange_Rate\":\"67\","
									+ "\"Transaction_Code\":\"TR12\",\"Notes\":\"This is a merchant transaction.\","
									+ "\"Reference_Number\":\"REF991\",\"Device_Information\":\"xiomi Note11\","
									+ "\"MCC\":\"M123\",\"CVM\":\"OTP\",\"Regulatory_Compliance_Information\":\"KYC\","
									+ "\"Payer_Details\":{\"Payer_PSP\":\""+PAYER_PSP_VAR+"\",\"Payer_Name\":\"Payer\","
											+ "\"Bank_Account\":\"HDFC\",\"Account_Type\":\"Savings\",\"IFSC\":\"HDF01\","
											+ "\"Mobile_Number\":\"9887776676\",\"Address\":\"payer_address@123\","
											+ "\"Ip_Address\":\"1235@fghj\",\"Mail_Id\":\"mohoan@gmail.com\","
											+ "\"Balance\":\"690000.90\"},\"Payee_Details\":{\"Payee_PSP\":\""+PAYEE_PSP_VAR+"\","
													+ "\"Payee_Name\":\"Payee\",\"Bank_Account\":\"ICICI\","
													+ "\"Account_Type\":\"Savings\",\"IFSC\":\"ICIC01\","
													+ "\"Mobile_Number\":\"9886662222\",\"Address\":\"payee_address@123\","
													+ "\"Mail_Id\":\"deepak.h@gmail.com\"},\"Transaction_Status\":\"Completed\","
													+ "\"isUPITransaction\":true,\"Sender_Source\":\"Remitter\","
													+ "\"Recipient_Destination\":\"Benificiary\"}";
			given()
			.contentType(ContentType.JSON).body(reqBody)
			.when().post("http://49.249.29.5:8091/add-transaction")
			.then().log().all();

		}

	}

}
