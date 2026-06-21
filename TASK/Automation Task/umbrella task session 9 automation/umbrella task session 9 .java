import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;


public class UmbrellaSimple {
    
public static void main(String[] args) throws InterruptedException {
   

     
WebDriver driver = new ChromeDriver();
        
driver.manage().window().maximize();

   
     
       
driver.get("https://umbrella-egypt.com/customer/auth/login");

   


           
driver.findElement(By.cssSelector(".fa-facebook")).click();

        switchToNewTabAndPrint(driver);

      
        
driver.findElement(By.cssSelector(".fa-instagram")).click();

        switchToNewTabAndPrint(driver);

 
       
driver.findElement(By.cssSelector(".fa-linkedin")).click();

        switchToNewTabAndPrint(driver);

 

       
driver.quit();

    }

    
}

  
 public static void switchToNewTabAndPrint(WebDriver driver) {
       

        
ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());


        
driver.switchTo().window(tabs.get(1));
        


        
       
System.out.println("URL: " + driver.getCurrentUrl());
 

       
        
      
 driver.close();
    

    
                
driver.switchTo().window(tabs.get(0));

    }}