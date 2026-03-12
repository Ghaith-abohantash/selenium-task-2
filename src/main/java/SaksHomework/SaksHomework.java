package SaksHomework;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SaksHomework {

    public static void main(String[] args) throws InterruptedException {

        String email = "s12011251@stu.najah.edu";
        String password = "Ghaith123-";
        String firstName = "Ghaith";

        ChromeOptions options = new ChromeOptions();
        options.addArguments("user-data-dir=C:\\SeleniumProfile");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            driver.get("https://www.saksfifthavenue.com/");
            Thread.sleep(7000);

            WebElement logo = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("header a[href='/']"))
            );
            System.out.println("Step 1 - Logo displayed: " + logo.isDisplayed());

            boolean emailSignUp = driver.findElement(By.id("footer-email-signup")) != null;
            System.out.println("Step 2a - E-mail sign up exists: " + emailSignUp);

            WebElement myAccount = driver.findElement(By.cssSelector("a[href*='account/login']"));
            System.out.println("Step 2b - My Account exists: " + (myAccount != null));

            boolean myBag = (Boolean) js.executeScript(
                    "var el = document.querySelectorAll('a, span');" +
                    "for(var i=0; i<el.length; i++){" +
                    "  if(el[i].innerText.trim().toLowerCase().includes('bag') || " +
                    "     (el[i].getAttribute('aria-label')||'').toLowerCase().includes('bag'))" +
                    "    return true;" +
                    "} return false;"
            );
            System.out.println("Step 2c - My Bag exists: " + myBag);

            js.executeScript("arguments[0].click();", myAccount);
            Thread.sleep(5000);
            System.out.println("Step 3 - Clicked My Account link");

            js.executeScript(
                    "var links = document.querySelectorAll('a, button, span');" +
                    "for(var i=0; i<links.length; i++){" +
                    "  if(links[i].innerText.trim().includes('HAVE AN ACCOUNT')){" +
                    "    links[i].click(); break;" +
                    "  }" +
                    "}"
            );
            Thread.sleep(3000);

            String loginFormTitle = (String) js.executeScript(
                    "var h = document.querySelectorAll('h1,h2,h3');" +
                    "for(var i=0; i<h.length; i++){" +
                    "  if(h[i].innerText.trim() === 'Sign In') return h[i].innerText.trim();" +
                    "} return 'NOT FOUND';"
            );
            System.out.println("Step 4 - Login form title: \"" + loginFormTitle + "\"");

            WebElement emailField = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("login-form-email"))
            );
            typeSlowly(emailField, email);

            WebElement passwordField = driver.findElement(By.id("login-form-password"));
            typeSlowly(passwordField, password);
            System.out.println("Step 5 - Entered email and password");

            driver.findElement(By.cssSelector("button.btn-primary.account-btn")).click();
            System.out.println("Step 6 - Clicked SIGN IN");
            Thread.sleep(10000);
            System.out.println("   Login URL: " + driver.getCurrentUrl());

            driver.get("https://www.saksfifthavenue.com/");
            Thread.sleep(5000);

            String headerText = driver.findElement(By.tagName("header")).getText();
            boolean containsName = headerText.toLowerCase().contains(firstName.toLowerCase());
            System.out.println("Step 7 - Header contains '" + firstName + "': " + containsName);

            System.out.println("\n✅ ALL 7 TESTS COMPLETED!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            driver.quit();
        }
    }

    private static void typeSlowly(WebElement field, String text) throws InterruptedException {
        field.click();
        field.sendKeys(Keys.CONTROL + "a");
        field.sendKeys(Keys.DELETE);
        for (char c : text.toCharArray()) {
            field.sendKeys(String.valueOf(c));
            Thread.sleep(50);
        }
        field.sendKeys(Keys.TAB);
        Thread.sleep(500);
    }
}