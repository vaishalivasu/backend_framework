package PanCardMock;

import org.mockito.Mockito;

class PANCard {
	public  String isValid(String pancard) {
		if (pancard.matches("[A-Z]{5}[0-9]{4}[A-Z]") == true) {
			return "is valid PAN";
		} else {
			return "is invalid pan";
		}
	}
	
	public static PANCard getMockObject() {
		PANCard mocObj = Mockito.mock(PANCard.class);
		Mockito.when(mocObj.isValid("ABCDE1234A")).thenReturn("valid pan card");
		Mockito.when(mocObj.isValid("ABCDE1234B")).thenReturn("valid pan card");
		Mockito.when(mocObj.isValid("ABCDE1234C")).thenReturn("invalid pan card");
		
		return mocObj;
	}
}

public class MockingTest {

	public static void main(String[] args) {
		//System.out.println(PANCard.isValid("ABCDE1234Aa"));
		PANCard obj = PANCard.getMockObject();
		
		System.out.println(obj.isValid("ABCDE1234A"));
	
	

}
	}
