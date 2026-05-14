package Helper_Package;

import java.io.IOException;

public class File_Reader {
	public File_Reader() {
	}
	
	
	public static File_Reader getInstance() {
		
		File_Reader fr = new File_Reader();
		return fr;
		
	} 
	
	public Configuration_Reader getInstanceAR() throws IOException {
		
		Configuration_Reader cr = new Configuration_Reader();
		
		return cr;
		
	}

}
