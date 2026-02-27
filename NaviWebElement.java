/*WebElement Methods Assignment
Navigate to "https://www.demoblaze.com/"
Get the text of "Samsung Galaxy S6" and print
Click the link of "Samsung Galaxy S6"
Click "Add to Cart" button*/

package webpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NaviWebElement {
	
	public static void main(String[] args) throws InterruptedException {
		
		String url = "https://www.demoblaze.com/";
		WebDriver navi= new ChromeDriver();
		
		navi.get(url);
		navi.manage().window().maximize();
		
		Thread.sleep(3000);
		WebElement txt =navi.findElement(By.linkText("Samsung Galaxy S6"));
		//System.out.println(txt.getText());
		
		Thread.sleep(3000);
		txt.click();
		Thread.sleep(3000);
		
		WebElement cart = navi.findElement(By.cssSelector("a[onclick='addToCart(1)']"));
		cart.click();
		
		Thread.sleep(3000);
		navi.switchTo().alert();
		
		
		navi.quit();	
	}

}
