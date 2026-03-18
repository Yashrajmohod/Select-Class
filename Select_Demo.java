package ActionsClasses;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Select_Demo {
	@Test
	public void TestSelect () {
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in/Register.html");
		
		WebElement drpdwn = driver.findElement(By.id("Skills"));
				
		Select sc = new Select(drpdwn);
		
		///Select Value With Index Value 
		//sc.selectByIndex(4);
		sc.selectByValue("PT Modeler");
		
		///Select Value With Visible Text
		//sc.selectByVisibleText("PT Modeler");
		
		
	//	List<WebElement> allSkills = sc.getOptions();		
	//	for(WebElement option : allSkills){		
	//		System.out.println(option.getText());
		
		WebElement SelectedValue = sc.getFirstSelectedOption();
		System.out.println(SelectedValue.getText());
		
		}

			
				
	}

//}
