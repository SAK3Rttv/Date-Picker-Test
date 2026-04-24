package ch8_4;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePickerTest {
	protected WebDriver driver;
	private WebDriverWait wait;
	private WebElement frameE;
	private WebElement dataPickerE;
	
	private static String baseUrl = "https://jqueryui.com/datepicker/";
	
	private By dataPicker = By.xpath("//input[@id='datepicker']");
	private By iframe = By.xpath(".//iframe[@class='demo-frame']");
	
	@BeforeTest
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(baseUrl);
		System.out.println("The browser has been opened");
	}
	
	@Test
	public void test() {
		wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		frameE = driver.findElement(iframe);
		driver.switchTo().frame(frameE);
		dataPickerE = driver.findElement(dataPicker);
		
		System.out.println("Switched to iframe date succesfully!");
		
		Calendar calender= Calendar.getInstance();
		
		// Get previous date
//		calender.add(Calendar.DATE, -10);
		Date date = calender.getTime();
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		String formattedDate = sdf.format(date);
		
		dataPickerE.click();
		System.out.println("Click picker date successfully!");
		
		dataPickerE.clear();
		dataPickerE.sendKeys(formattedDate,Keys.TAB);
		
		String selectedDate = dataPickerE.getAttribute("value");
		System.out.println("Selected date in input field: " + selectedDate);
	}
	
	@AfterTest
	public void tearDown() {
		System.out.println("The browser has been closed");
		if(driver!=null) {
			driver.quit();
		}
	}
}
