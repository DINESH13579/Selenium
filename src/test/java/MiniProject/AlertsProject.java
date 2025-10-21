//
//package MiniProject;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
////import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.junit.jupiter.api.Test;
//
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.time.Duration;
//import java.util.Properties;
//
//public class AlertsProject {
//
//    WebDriver driver;
//
//    @Test
//    public void alert() throws InterruptedException, IOException {
//    	AlertsProject aProject=new AlertsProject();
//    	aProject.setupDriver();
//    	aProject.navigateToAlertsPage();
//    	aProject.handleAlertWithOK();
//    	aProject.handleAlertWithCancel();
//        Properties properties=new Properties();
//        FileInputStream fileInputStream=new FileInputStream("src/test/java/MiniProject/Alers.properties");
//        properties.load(fileInputStream);
//        String nameString=properties.getProperty("name");
//        aProject.handlePromptAlert(nameString);
//        aProject.tearDown();
//    }
//
//    public void setupDriver() {
//        driver = new ChromeDriver();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        driver.manage().window().maximize();
//        driver.get("https://demo.automationtesting.in/Alerts.html");
//    }
//
//    public void navigateToAlertsPage() {
//        WebElement switchToMenu = driver.findElement(By.xpath("//*[@id=\"header\"]/nav/div/div[2]/ul/li[4]"));
//        WebElement alertsMenu = driver.findElement(By.xpath("//a[text()='Alerts']"));
//        new Actions(driver).moveToElement(switchToMenu).moveToElement(alertsMenu).click().build().perform();
//    }
//
//    public void handleAlertWithOK() throws InterruptedException {
//        driver.findElement(By.xpath("//a[text()='Alert with OK ']")).click();
//        driver.findElement(By.xpath(" //button[@class='btn btn-danger']")).click();
//        Thread.sleep(3000);
//
//        try {
//            Alert alert = driver.switchTo().alert();
//            System.out.println("Alert is present ");
//            alert.accept();
//        }
//        catch (NoAlertPresentException e) {
//            System.out.println("No  alert is present.");
//        }
//    }
//
//    public void handleAlertWithCancel() throws InterruptedException {
//        driver.findElement(By.xpath("//a[text()='Alert with OK & Cancel ']")).click();
//        driver.findElement(By.xpath("//button[text()='click the button to display a confirm box ']")).click();
//        Thread.sleep(3000);
//
//        try {
//            Alert alert = driver.switchTo().alert();
//            System.out.println("Confirmation alert is present");
//            alert.dismiss();
//        } catch (NoAlertPresentException e) {
//            System.out.println("No confirmation alert is present.");
//        }
//
//        WebElement result = driver.findElement(By.id("demo"));
//        
//        if (result.isDisplayed()) {
//            System.out.println(result.getText() + " is displayed");
//        } else {
//            System.out.println(result.getText() + " is not displayed");
//        }
//        
//    }
//
//    public void handlePromptAlert(String name) throws InterruptedException {
//    	 
//        driver.findElement(By.xpath("//a[normalize-space()='Alert with Textbox']")).click();
//        driver.findElement(By.xpath("//button[normalize-space()='click the button to demonstrate the prompt box']")).click();
//       
//        
//        try {
//            Alert alert = driver.switchTo().alert();
//            alert.sendKeys(name);
//            System.out.println("Prompt alert is present");
//            alert.accept();
//            
//        } catch (NoAlertPresentException e) {
//            System.out.println("No prompt alert is present.");
//        }
//
//        WebElement result = driver.findElement(By.id("demo1"));
//        if (result.isDisplayed()) {
//            System.out.println(result.getText() + " is displayed");
//        } else {
//            System.out.println(result.getText() + " is not displayed");
//        }
//    }
//
//    public void tearDown() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}
