package com.example;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.Keys;
public class employee {
    private String nom;
    private String prenom;
    private String email;
    private String numero_de_telephone;
    private String poste;
    private String genre;
    private String date_de_naissance;
    private String date_d_embauche;
    private String salaire;
    private String departement;
    private String adresse;



public  employee(String nom, String prenom, String email, String numero_de_telephone, String poste, String genre, String date_de_naissance, String date_d_embauche, String salaire, String departement, String adresse) {
    this.nom = nom;
    this.prenom = prenom;
    this.email = email;
    this.numero_de_telephone = numero_de_telephone;
    this.poste = poste;
    this.genre = genre;
    this.date_de_naissance = date_de_naissance;
    this.date_d_embauche = date_d_embauche;
    this.salaire = salaire;
    this.departement = departement;
    this.adresse = adresse;
}
public void remplir(WebDriver driver , WebDriverWait wait1) {
    WebElement createEmployee= wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("/html/body/div[2]/main/div/div/div[1]/button")));
            createEmployee.click();
    WebElement nomField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-firstName\"]")));
            nomField.sendKeys(this.nom);
    WebElement prenomField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-lastName\"]")));
            prenomField.sendKeys(this.prenom);
    WebElement emailField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-email\"]")));
            emailField.sendKeys(this.email);
    WebElement numeroField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-phone\"]")));
            numeroField.sendKeys(this.numero_de_telephone); 
    WebElement posteField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-position\"]")));
            posteField.sendKeys(this.poste);
            Actions actions = new Actions(driver);
    if (this.genre.equals("F")) {
                WebElement genreField = wait1.until(
                    ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"radix-_r_o_\"]/div[2]/div[3]/div[2]/button")));
                genreField.click();
                for (int i = 0; i < 1; i++) {
    actions.sendKeys(Keys.DOWN).perform();
            }
            genreField.sendKeys(Keys.ENTER);
    
    

    WebElement date1 = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-dob\"]")));
            date1.click();
    String day=this.date_de_naissance.substring(0,2);
    String month=this.date_de_naissance.substring(3,5);
    String year_1=this.date_de_naissance.substring(6,10);

    date1.sendKeys(day );
   
    date1.sendKeys(month);
    
    date1.sendKeys(year_1);
    
    
    date1.sendKeys(Keys.TAB);
    date1.sendKeys(Keys.TAB);


    String day2=this.date_d_embauche.substring(0,2);
    String month2=this.date_d_embauche.substring(3,5);
    String year_2=this.date_d_embauche.substring(6,10);
    WebElement date2 = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-hireDate\"]")));
            date2.click();
    date2.sendKeys(day2 );
    
    date2.sendKeys(month2);
    date2 .sendKeys(year_2);
    date1.sendKeys(Keys.TAB);  
    




    WebElement salaireField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-salary\"]")));
            salaireField.sendKeys(this.salaire);


    WebElement departementField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-department\"]")));
            departementField.sendKeys(this.departement);


    WebElement adresseField = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"ef-address\"]")));
            adresseField.sendKeys(this.adresse);
    WebElement submitButton = wait1.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"radix-_r_o_\"]/div[3]/button[2]")));
            submitButton.click();
}
}