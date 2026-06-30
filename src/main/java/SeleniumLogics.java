import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;
import java.util.Set;

public class SeleniumLogics {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.google.com/");
        String parent=driver.getWindowHandle();
        driver.findElement(By.id("APjFqb")).sendKeys("chandra shekhar");
        Thread.sleep(5000);
        List<WebElement> list = driver.findElements(By.xpath("//div[@class='wM6W7d']/child::span"));
//        list.stream().filter(n -> n.getText().equals("Chandra Shekhar")).forEach(n -> n.click());
        driver.switchTo().newWindow(WindowType.TAB);
        driver.navigate().to("https://www.instagram.com/?hl=en");
        driver.switchTo().newWindow(WindowType.TAB);
        driver.get("https://www.facebook.com/");

         Set<String> windIds= driver.getWindowHandles();
         for(String winId:windIds){
             if(driver.switchTo().window(winId).getTitle().equals("Instagram")){
               String url=  driver.getCurrentUrl();
                 System.out.println(url);
                 Thread.sleep(2000);
                 driver.findElement(By.xpath("(//span[.='Log in with Facebook'])[2]")).click();
                 Thread.sleep(2000);
                 break;
             }
         }
driver.switchTo().window(parent);

//        driver.close();

        //        try {
//            for (WebElement ele : list) {
//                if (ele.getText().equals("Chandra Shekhar")) {
//                    System.out.println(ele.getText());
//                    ele.click();
//                }
//            }
//        }catch (Exception e){
//
//        }finally {
//            driver.quit();
//            System.out.println("closed");
//        }
    }
}
