package com.nttdata.stepsdefinitions;

import com.nttdata.steps.InventorySteps;
import com.nttdata.steps.LoginSteps;
import io.cucumber.java.PendingException;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;


public class LoginStepsDef {

    private WebDriver driver;


    private InventorySteps inventorySteps(WebDriver driver){
        return new InventorySteps(driver);
    }


    @Y("también valido que al menos exista un item")
    public void también_valido_que_al_menos_exista_un_item() {
        int itemsListSize = inventorySteps(driver).getItemSize();
        //prueba: validar que al menos exista un item
        screenShot();
        Assertions.assertTrue(itemsListSize > 0, "El tamaño de la lista es: " + itemsListSize);

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    @Dado("que estoy en la pagina de la tienda qalab.bengs.com\\/store")
    public void queEstoyEnLaPaginaDeLaTiendaQalabBengsComStore() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store");
        screenShot();
    }

    @Y("me logueo con mi usuario: {string} y contraseña: {string}")
    public void meLogueoConMiUsuarioYContraseña(String user, String pass) {
        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.redireccion_login();
        loginSteps.typeUser(user);
        loginSteps.typePassword(pass);
        loginSteps.login();
        screenShot();
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.IrCategoriaClothesySubMenuMen();
        screenShot();
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int unidades) {
        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.SeleccionarPrimerProducto();
        screenShot();
    }

    @Entonces("valido en el popup la confirmacion del producto agregado {string}")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado(String mensajeconfirmacion) {
        String mensajeesperado = "";
        LoginSteps loginSteps = new LoginSteps(driver);
        mensajeesperado = loginSteps.ValidarConfirmacionCarrito();
        Assertions.assertEquals(mensajeconfirmacion, mensajeesperado);
    }



    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        Boolean valorValidacion = false;
        LoginSteps loginSteps = new LoginSteps(driver);
        valorValidacion = loginSteps.ValidarTotal();
        Assertions.assertEquals(true, valorValidacion);
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.finzalizarCompra();
        screenShot();
    }
}
