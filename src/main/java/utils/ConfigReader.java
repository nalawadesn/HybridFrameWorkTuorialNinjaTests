package utils;


import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
	
	private Properties prop;
	public ConfigReader()
	{
		try {
				FileInputStream configFile=new FileInputStream(System.getProperty("user.dir")+"/src/main/resource/config.properties");
				prop=new Properties();
				prop.load(configFile);
			}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.println("Config file not found....");
		}
	}
	
	public String getProperty(String parameterName)
	{
		
		if(prop.getProperty(parameterName)==null)
	    {
			System.out.println("Provided property dosen't exist");
		}
			return prop.getProperty(parameterName);
	}
	

}
