package dataDrivenTesting;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFromJson {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		FileReader reader=new FileReader("./src/test/resources/ninzaData.json");
		
		JSONParser jparser= new JSONParser();	
		Object javaObj=jparser.parse(reader);
		
		JSONObject jsObj=(JSONObject)javaObj;
		
		String BROWSER=jsObj.get("browser").toString();
		String URL=jsObj.get("url").toString();
		String USERNAME=jsObj.get("username").toString();
		String PASSWORD=jsObj.get("password").toString();
		  
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);

	}

}
