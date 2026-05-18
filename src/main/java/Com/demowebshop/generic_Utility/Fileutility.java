package Com.demowebshop.generic_Utility;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Fileutility
{

	public String filepath = "./src/test/resources/DWS_CommonData/commondata.properties";
	
	public String fetchDataFromPropertyFile(String KeyName) throws IOException
					
	{
		//this.filepath=filepath;
		File file=new File(filepath);
		FileInputStream fis= new FileInputStream(file);
		Properties prop=new Properties();
		prop.load(fis);
		String value=prop.getProperty(KeyName);
		fis.close();
		return value;
					}
						

}


