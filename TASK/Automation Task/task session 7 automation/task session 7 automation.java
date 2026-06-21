import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;


public class BrowserAssignment {
    
public static void main(String[] args) 
throws InterruptedException{
    
    
// 1. Open the browser
        
WebDriver driver = new ChromeDriver();

        
// 2. Maximize the browser window
        
driver.manage().window().maximize();

        
// 3. Navigate to https://www.youtube.com
        driver.get("https://www.youtube.com");

 
// 4. Refresh the YouTube page

driver.navigate().refresh();

        
// 5. Navigate to https://www.facebook.com
        driver.navigate().to("https://www.facebook.com");

        // 6. Navigate back to "YouTube"
        
driver.navigate().back();

        
// 7. Minimize the browser window
        
driver.manage().window().minimize();
        
        
// ≈Ìﬁ«›     
Thread.sleep(2000);

        
// 8. Quit the browser
        
driver.quit();
    


}
}