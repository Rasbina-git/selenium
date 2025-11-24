package dataDrivenTesting;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class DataFromJson {

	public static void main(String[] args) throws IOException, ParseException  {
		// TODO Auto-generated method stub
		FileReader fis=new FileReader("./src/test/resources/ninzaData.json");
		
		JSONParser jparser= new JSONParser();	
		Object javaObj=jparser.parse(fis);
		
		JSONObject jsObj=(JSONObject)javaObj;
		
		Object BROWSER=jsObj.get("browser");
		Object URL=jsObj.get("url");
		Object USERNAME=jsObj.get("username");
		Object PASSWORD=jsObj.get("password");
		  
		System.out.println(BROWSER);
		System.out.println(URL);
		System.out.println(USERNAME);
		System.out.println(PASSWORD);
		
		
		
		
		

	}

}
