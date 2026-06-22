

package com.example;

/**
 * Hello world!
 *
 */
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
public class App {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://dashboard-h-rv2-abb1.vercel.app/login");
            driver.manage().window().maximize();

            WebElement connectionBox = driver.findElement(By.id("email"));
            connectionBox.click();
            connectionBox.sendKeys("firashelali7@gmail.com");
            WebElement password = driver.findElement(By.id("password"));
            password.sendKeys("Linda098**");
            
            WebElement loginButton = driver.findElement(By.xpath("/html/body/div[2]/div[2]/div[2]/form/button"));
            loginButton.click();
            WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(20));
            WebElement employees = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/div/div[2]/div/div[2]/div[1]/div[2]/ul/li[2]/a")));
            
            employees.click();
            List<employee> employeesList = new ArrayList<>();
            List<String> lines = Files.lines(Paths.get("demo/src/main/java/com/example/liste_employes.csv")).collect(Collectors.toList());
            lines.remove(0); // Remove the header line
            for (   String line : lines) {
                System.out.println(line);
                
            }
            for (String line : lines) {
                String[] values = line.split(";");
                if (values.length == 11) {
                    employee employee = new employee(values[0], values[1], values[2], values[3], values[4], values[5], values[6], values[7], values[8], values[9], values[10]);
                    employeesList.add(employee);
                    employee.remplir(driver, wait1);
                }

            }


            
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
