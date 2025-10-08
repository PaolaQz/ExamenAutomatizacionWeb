package com.nttdata.steps;

import com.nttdata.page.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;


public class LoginSteps {

    private WebDriver driver;

    //constructor
    public LoginSteps(WebDriver driver){
        this.driver = driver;
    }


    public void typeUser(String user){
        WebElement userInputElement = driver.findElement(LoginPage.userInput);
        userInputElement.sendKeys(user);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(LoginPage.loginButton));


    }


    public void typePassword(String password){

        this.driver.findElement(LoginPage.passInput).sendKeys(password);
    }

    public void login(){

        this.driver.findElement(LoginPage.loginButton).click();
    }

    public void redireccion_login(){
        this.driver.findElement(LoginPage.redireccionarLogin).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
    }

    public void IrCategoriaClothesySubMenuMen(){
        this.driver.findElement(LoginPage.CategoriaClothes).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        this.driver.findElement(LoginPage.SubCategoriaMen).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
    }
    public void SeleccionarPrimerProducto(){
        this.driver.findElement(LoginPage.PrimerProducto).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        this.driver.findElement(LoginPage.upCantidad).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        this.driver.findElement(LoginPage.BtnAddtoCar).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));

    }
    public String ValidarConfirmacionCarrito(){
        return this.driver.findElement((LoginPage.nombreproducto)).getAttribute("innerText");

    }
    public Boolean ValidarTotal(){
        float costouni = Float.parseFloat(this.driver.findElement((LoginPage.Costounitario)).getAttribute("innerText").substring(3));
        int cantidad = Integer.parseInt(this.driver.findElement((LoginPage.cantidadElegida)).getAttribute("innerText"));
        float TotalPagina = Float.parseFloat(this.driver.findElement((LoginPage.totalCarrito)).getAttribute("innerText").substring(3));

        if (costouni * cantidad == TotalPagina){
            return true;
        }else{
            return false;
        }
    }
    public void finzalizarCompra(){

        this.driver.findElement(LoginPage.btnFinalizarCompra).click();
    }

}
