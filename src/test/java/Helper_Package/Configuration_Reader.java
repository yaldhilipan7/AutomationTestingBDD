package Helper_Package;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuration_Reader {
	
	public static Properties p;

	public Configuration_Reader() throws IOException {
		
	File config = new File("C:\\Users\\Admin\\eclipse-workspace\\AutomationTestingBDD\\src\\test\\java\\Dot_Properties\\Data_Property");
	
	FileInputStream fis = new FileInputStream(config);
	
	p = new Properties();
	
	p.load(fis);
	
	}
	
	public String Base_url() {
		String property = p.getProperty("Application_Url");
		return property;
		
	} 
	

}
