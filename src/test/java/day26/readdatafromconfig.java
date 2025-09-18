package day26;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class readdatafromconfig {

	public static void main(String[] args) throws IOException {
		//location of properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\testdata\\config.properties");
		
		//loading properties file
		Properties propertiesobj = new Properties();
		propertiesobj.load(file);
		
		//read data from properties file
		String url = propertiesobj.getProperty("url");
		String email = propertiesobj.getProperty("email");
		String username = propertiesobj.getProperty("username");
		String password = propertiesobj.getProperty("password");
		
		//print config data
		Set<Object> keynames = propertiesobj.keySet();
		System.out.println(keynames);
		
		Collection<Object> valueName = propertiesobj.values();
		System.out.println(valueName);
	}

}
