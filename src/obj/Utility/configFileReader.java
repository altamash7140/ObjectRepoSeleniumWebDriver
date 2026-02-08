package obj.Utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class configFileReader {
    Properties pro;

    public configFileReader() {
        try {
            pro = new Properties();

            File src = new File("C:\\Selenium BootCamp 2026\\ObjectRepoSelleniumWebDriver\\PropertiesFile\\config.property");

            FileInputStream fis = new FileInputStream(src);
            pro.load(fis);
            fis.close();
        } catch (Exception e) {
            System.out.println("Exception is...." + e.getMessage());
        }
    }

    public String getEdgePath() {
        return pro.getProperty("EdgeDriver");
    }

    public String getAppUrl() {
        return pro.getProperty("BaseUrl");
    }

    public String Uname() {
        return pro.getProperty("Uname");
    }

    public String PWord() {
        return pro.getProperty("Password");
    }

    public String SignButton() {
        return pro.getProperty("SignIn");
    }
}