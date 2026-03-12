package testBase;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseClass {

    public static WebDriver driver;
    public Logger logger;
    public Properties properties;

    @BeforeClass(groups = {"sanity","regression","master"})
    @Parameters({"OS","browser"})
    public void setup( String os,String br) throws IOException {

        //load config.properties file
        FileReader file=new FileReader("./src//test//resources//config.properties");
        properties=new Properties();
        properties.load(file);

        logger= LogManager.getLogger(this.getClass());

        switch (br.toLowerCase()){
            case "chrome": driver=new ChromeDriver();break;
            case "firefox": driver=new FirefoxDriver();break;
            case "edge": driver=new EdgeDriver();break;
            default:System.out.println("Invalid Browser name..");return;
        }

        driver.manage().deleteAllCookies();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get(properties.getProperty("appURL"));
        driver.manage().window().maximize();
    }
    @AfterClass(groups = {"sanity","regression","master"})
    public void tearDown(){
        driver.quit();
    }

    public String randomString(){
        String generatedString=RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }
    public String randomNumber(){
        String generatedNumber=RandomStringUtils.randomNumeric(10);
        return generatedNumber;
    }
    public String randomAlphaNo() {
        String generatedAlphaNumber = RandomStringUtils.randomAlphanumeric(10);
        return generatedAlphaNumber;
    }

    public String captureScreen(String tname){
        String timeStamp=new SimpleDateFormat("yyyymmddhhmmss").format(new Date());

        TakesScreenshot screenshot=(TakesScreenshot) driver;
        File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+tname+" "+timeStamp+".png";
        File targetfile=new File(targetFilePath);

        sourceFile.renameTo(targetfile);
        return targetFilePath;
    }
}
