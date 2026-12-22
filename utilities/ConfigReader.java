package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	

	private static Properties prop= new Properties();
	
	static {
		try {
			
			FileInputStream file=new FileInputStream("src/test/resources/config.properties");
			prop.load(file);
			file.close();
			
		}catch (IOException e) {
			throw new RuntimeException("Config.properties file not found");
		
		}
	}
	
		public static String get(String key) {
			return prop.getProperty(key);
		}
		
}