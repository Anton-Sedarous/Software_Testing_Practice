import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentSolution {


    public static void main(String[] args)
 throws InterruptedException {




// 1       
WebDriver driver = new ChromeDriver();

     
   
// 2       
driver.manage().window().maximize();


        
// 3        
driver.get("https://www.automationexercise.com");
        
Thread.sleep(2000);

  
      
// 4        
driver.findElement(By.linkText("Signup / Login")).click();

Thread.sleep(2000);

        

// 5 
driver.findElement(By.name("name")).sendKeys("TestUser");
 
driver.findElement(By.name("email")).sendKeys("test" + System.currentTimeMillis() + "@mail.com");


driver.findElement(By.xpath("//button[text()='Signup']")).click();

Thread.sleep(4000);


driver.findElement(By.xpath("//button[text()='Continue']")).click();

Thread.sleep(2000);



// 6 
driver.findElement(By.linkText("Products")).click();

Thread.sleep(2000);




// 7       
WebElement search = driver.findElement(By.id("search_product"));
        
search.sendKeys("blue");
        
driver.findElement(By.id("submit_search")).click();
        
Thread.sleep(2000);

    
    
// 8         
WebElement thirdProduct =
                
driver.findElements(By.cssSelector(".product-image-wrapper")).get(2);

 
       
// 9         
String name = thirdProduct.findElement(By.tagName("p")).getText();
        
String price = thirdProduct.findElement(By.tagName("h2")).getText();

        System.out.println("Product Name: " + name);
        
System.out.println("Product Price: " + price);

   
     
// 10      
thirdProduct.findElement(By.linkText("Add to cart")).click();
        
Thread.sleep(2000);

   
     
// 11 View Cart
        
driver.findElement(By.linkText("View Cart")).click();
        
Thread.sleep(2000);

        

// 12 
checkout
 WebElement checkoutBtn =
driver.findElement(By.linkText("Proceed To Checkout"));

   String color = checkoutBtn.getCssValue("background-color");

        System.out.println("Checkout button color: " + color);

    
    
// 13 Proceed To Checkout
        
checkoutBtn.click();
        
Thread.sleep(2000);

 
       
// 14 Place Order
        
driver.findElement(By.linkText("Place Order")).click();
        
Thread.sleep(2000);

 
       
// 15         
System.out.println("Order placed successfully");

  
      
// 16 
driver.quit();
    }