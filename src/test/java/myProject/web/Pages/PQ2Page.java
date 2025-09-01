package myProject.web.Pages;

import config.web.WebDriverHelper;
import lombok.extern.java.Log;
import myProject.web.PageObjects.PQ2PageObjects;
import org.apache.commons.lang3.StringUtils;
import org.json.simple.JSONObject;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.SkipException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

import java.time.Duration;

import static myProject.StepsDefinitions.Hooks.driver;

@Log

public class PQ2Page extends WebDriverHelper {

    PQ2PageObjects pQ2PageObjects = new PQ2PageObjects();
    WebDriverWait wait = new WebDriverWait(driver, EXPLICIT_TIMEOUT);


    public void login(WebDriver driver, String user, String pass) {
        fillUsername(driver, user);
        fillPassword(driver, pass);
        clickLoginButton(driver);

    }

    /* ---------- Login helpers ---------- */

    public void fillUsername(WebDriver driver, String user) {
        WebElement userNameElm = getElement(driver, pQ2PageObjects.userLoc);

        if (StringUtils.isEmpty(user)) {
            throw new SkipException("Variable user is empty");
        }

        if (userNameElm != null) {
            userNameElm.sendKeys(user);
        } else {
            throw new SkipException("Username text box is not present");
        }
    }

    public void fillPassword(WebDriver driver, String password) {
        WebElement userPasswordElm = getElement(driver, pQ2PageObjects.passwordLoc);

        if (StringUtils.isEmpty(password)) {
            throw new SkipException("Variable password is empty");
        }

        if (userPasswordElm != null) {
            userPasswordElm.sendKeys(password);
        } else {
            throw new SkipException("Password text box is not present");
        }
    }

    public void clickLoginButton(WebDriver driver) {
        WebElement loginButtonElm = getElement(driver, pQ2PageObjects.buttonLoginLoc);

        if (loginButtonElm != null) {
            loginButtonElm.click();
        } else {
            throw new SkipException("Login Button is not present");
        }
    }

    public WebElement theAdminUserIsLoggedIn(WebDriver driver) {
        return getElement(driver, pQ2PageObjects.tituloLoc);
    }




        //metodo
        public void armarRequisicion(WebDriver driver, String cliente, String comentario) {
            //clickHamburgerMenu(driver);
            selectBuzonOption(driver);
            searchClient(driver, cliente);
            selectClient(driver, cliente);
            writeComment(driver, comentario);
            clickAgregar(driver);
            clickEnviar(driver);
            sleep(2);
        }

        /* ---------- Helpers ---------- */

        /*public void clickHamburgerMenu(WebDriver driver) {
            click(driver, pQ2PageObjects.menuLoc);
        }*/

        public void selectBuzonOption(WebDriver driver) {
            click(driver, pQ2PageObjects.buzonesLoc);
        }

        public void searchClient(WebDriver driver, String clientName) {
            WebElement search = getElement(driver, pQ2PageObjects.buscadorBuzonesLoc);
            if (search != null) {
                search.sendKeys(clientName);
            } else {
                throw new SkipException("No se encontró el campo de búsqueda");
            }
        }

        public void selectClient(WebDriver driver, String clientName) {
            if (clientName.equalsIgnoreCase("SILANES")) {
                click(driver, pQ2PageObjects.clienteSILANESLoc);
            } else {
                throw new SkipException("Cliente no implementado: " + clientName);
            }
        }

        public void writeComment(WebDriver driver, String comment) {
            WebElement commentField = getElement(driver, pQ2PageObjects.comentariosReqLoc);
            if (commentField != null) {
                commentField.sendKeys(comment);
            } else {
                throw new SkipException("No se encontró el campo de comentarios");
            }
        }

    public void clickAgregar(WebDriver driver) {
        WebElement agregarButton = getElement(driver, pQ2PageObjects.botonAgregarLoc);
        if (agregarButton != null) {
            agregarButton.click();
        } else {
            throw new SkipException("Agregar button is not present");
        }
    }

        public void clickEnviar(WebDriver driver) {
            click(driver, pQ2PageObjects.botonEnviarLoc);
        }



    //--------     Cotizar lo Cotizable     ------


    /*public void clickHamburgerMenu(WebDriver driver) {
        click(driver, pQ2PageObjects.menuLoc);
    }*/

    // 1. Entrar al módulo "Cotizar lo cotizable"
        public void clickCotizarLoCotizable(WebDriver driver) {
            click(driver, pQ2PageObjects.cotizarlocotizableLoc);
        }


    // 2. Buscar cliente en el buscador de requisiciones
    public void searchClientInRequisitions(WebDriver driver, String cliente) {
        WebElement buscador = getElement(driver, pQ2PageObjects.buscadorRequisicionesLoc);
        buscador.sendKeys(cliente);
    }

    // 3. Seleccionar tarjeta del cliente (por ejemplo, SILANES)
    public void selectClientCard(WebDriver driver) {
        click(driver, pQ2PageObjects.tarjetaSilanesLoc);
    }


    // 4. Abrir el selector de moneda
    /*public void openCurrencySelector(WebDriver driver) {
        click(driver, pQ2PageObjects.monedadeCotizacionLoc);
    }

    // 5. Seleccionar "Pesos"
    public void selectPesosCurrency(WebDriver driver) {
        click(driver, pQ2PageObjects.seleciondemonedaLoc);
    }*/

    // 6. Seleccionar la tarjeta (por ejemplo, #1)
    public void selectRequisitionCard(WebDriver driver) {
        click(driver, pQ2PageObjects.selectordeTarjetaLoc);
    }

    // 7. Buscar el producto
    public void searchProduct(WebDriver driver, String producto) {
        WebElement buscador = getElement(driver, pQ2PageObjects.buscadorCotizadorLoc);

        if (buscador != null) {
            buscador.sendKeys(producto);
            buscador.sendKeys(Keys.ENTER); // Envía ENTER después de escribir
        } else {
            throw new SkipException("No se encontró el buscador del cotizador");
        }
    }

    // 8. Seleccionar producto
    public void selectProduct(WebDriver driver) {
        click(driver, pQ2PageObjects.selecciondeproductoLoc);

    }

    // 9. Agregar al carrito
    public void addToCart(WebDriver driver) {
        click(driver, pQ2PageObjects.agregarproductoLoc);
    }

    // 10. Ir al carrito
    public void goToCart(WebDriver driver) {
        click(driver, pQ2PageObjects.vercarritoLoc);
    }

    // 11. Enviar cotización
    public void sendQuotation(WebDriver driver) {


        // Esperar a que el botón de enviar cotización esté visible y clickeable
        WebElement botonEnviar = wait.until(ExpectedConditions.elementToBeClickable(pQ2PageObjects.enviarcotizacionLoc));

        botonEnviar.click();

    }

    // 12. Confirmar envío PDF
    public void confirmSendPdf(WebDriver driver)throws InterruptedException {
        Thread.sleep(17000);

        WebElement botonAceptar = getElement(driver, pQ2PageObjects.enviarcotizacionpdfLoc);
        if (botonAceptar!=null) {
            botonAceptar.click();
        }else {
            throw new SkipException("El boton aceptar no se encontro");
        }
    }
    // 13. Enviar el mail de la cotizacion al cliente
    public void iSendMail(WebDriver driver)throws InterruptedException {
        Thread.sleep(3000);

        WebElement botonAceptar = getElement(driver, pQ2PageObjects.enviarmailalclienteLoc);
        if (botonAceptar!=null) {
            botonAceptar.click();
        }else {
            throw new SkipException("El boton enviar no se encontro");
        }
    }

//--------     Atender Cierre     ------

    // 1. Entrar al modulo Atender Cierre
    public void iralmoduloatendercierre(WebDriver driver) {
        click(driver, pQ2PageObjects.atendercierreLoc);
    }

    // 2. Buscar cliente en el buscador de requisiciones
    public void searchbyclientSILANES(WebDriver driver, String cliente) {
        WebElement buscador = getElement(driver, pQ2PageObjects.buscadoratendercierreLoc);
        buscador.sendKeys(cliente);
    }

    // 3. Seleccionar tarjeta del cliente
    public void selectclienteatendercierre(WebDriver driver) {
        click(driver, pQ2PageObjects.SeleccionarclienteLoc);
    }

    // 4. Seleccionar la tarjeta
    public void selectcardforquotationnumber(WebDriver driver) throws InterruptedException {
        Thread.sleep(7000);

        WebElement tarjetapresente = getElement(driver, pQ2PageObjects.tarjetasilanes1Loc);
        if (tarjetapresente!=null) {
            tarjetapresente.click();
        }else {
            throw new SkipException("El boton enviar no se encontro");
        }
    }

    // 5. Seleccionar las estrategias
    public void searchstrategy(WebDriver driver) {
        click(driver, pQ2PageObjects.seleccionarestrategiaLoc);
    }

    // 6. Seleccionar la estrategia ofensiva
    public void selectoffensivestrategy(WebDriver driver) {
        click(driver, pQ2PageObjects.SeleccionarofensivaLoc);
    }

    // 7. Seleccionar la tactica a utilizar
    public void selecttacticvaluebased(WebDriver driver) {
        click(driver, pQ2PageObjects.selecionarlatacticaLoc);
    }

    // 8. Ingresar los comentarios en cuadro de texto
    public void enterjustification(WebDriver driver, String justificacion) {
        WebElement cuadrodetexto = getElement(driver, pQ2PageObjects.justificacionestrategiaLoc);

        if (cuadrodetexto != null) {
            if (justificacion != null && !justificacion.trim().isEmpty()) {
                cuadrodetexto.sendKeys(justificacion);
                // cuadrodetexto.sendKeys(Keys.ENTER); // si también necesitas enviar ENTER
            } else {
                throw new SkipException("⚠️ La justificación está vacía o es null");
            }
        } else {
            throw new SkipException("⚠️ No se encontró el cuadro de texto");
        }
    }

    // 8. Dar click en boton aceptar
    public void acceptbuttoncoments(WebDriver driver) {
        click(driver, pQ2PageObjects.aceptarcomentariosLoc);
    }

    // 9. Establecer la estrtegia
    public void setstrategybutton(WebDriver driver) {
        click(driver, pQ2PageObjects.establecerestrategiaLoc);
    }

//--------     Junta Diaria    ------

    // 1. Inicia sesion con el usuario Dperalta
    public void loginDperalta(WebDriver driver, String userKey){
        JSONObject userData = getUserDataFromExternal(userKey);

        String user = userData.get("userName").toString();
        String pass = userData.get("password").toString();

        fillUsername(driver, user);
        fillPassword(driver, pass);
        clickLoginButton(driver);
    }

    // 2. Da click al modulo de junta diaria
    public void iralmodulojuntadiaria(WebDriver driver) {
        click(driver, pQ2PageObjects.juntadiariaLoc);
    }

    // 3. Da click en el nombre del vendedor
    public void seleccionaralvendedor(WebDriver driver) {
        click(driver, pQ2PageObjects.seleccionarEVILoc);
    }

    // 4. Da click en el flitro del buscador
    public void desplegarelfiltrodelbuscador(WebDriver driver) {
        click(driver, pQ2PageObjects.selecionarestrategiaLoc);
    }

    // 5. Selecciona el filtro a usar en el buscador que es por cliente
    public void seleccionarcliente(WebDriver driver) {
        click(driver, pQ2PageObjects.seleccionarclientedelalistaLoc);
    }

    // 6. Ingresa la palabra Silanes en el buscador para solo traer ese cliente
    public void buscarsilanesenjd(WebDriver driver, String producto) {
        WebElement buscador = getElement(driver, pQ2PageObjects.buscardorclientesilanesLoc);

        if (buscador != null) {
            buscador.sendKeys(producto);
            buscador.sendKeys(Keys.ENTER); // Envía ENTER después de escribir
        } else {
            throw new SkipException("No se encontró el buscador del cotizador");
        }
    }

    // 7. Selecciona la tarjeta de la cotización que buscamos
    public void seleccionartarjetaenJD(WebDriver driver) {
        click(driver, pQ2PageObjects.seleccionartarjetajdLoc);
    }

    // 8. Se publica la estrategia y se envia
    public void publicarestrategiaJD(WebDriver driver){
        click(driver, pQ2PageObjects.publicarestrategia);
    }

    //--------     Cerrar Oferta    ------


    // 1. Da click al modulo de Cerrar Oferta
    public void iralmodulocerraroferta(WebDriver driver){
        click(driver, pQ2PageObjects.cerrarofertaLoc);
    }

    // 2. Da click en el buscador
    public void buscarclienteCO(WebDriver driver, String cliente){
        WebElement buscador = getElement(driver, pQ2PageObjects.buscadorcerrarofertaLoc);
        buscador.sendKeys(cliente);
    }

    // 3. Seleciona la cotizacion a trabajar
    public void seleccionarclienteCOLoc(WebDriver driver){
        click(driver, pQ2PageObjects.seleccionarclienteCOLoc);
    }

    // 4. Seleccionart el checkbox de promesa de compra
    public void checkboxpromesadecompra(WebDriver driver){
        WebElement element = getElement(driver, pQ2PageObjects.checkboxdePdCLoc);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({behavior: 'auto', block: 'center', inline: 'center'});",
                element
        );
        click(driver, pQ2PageObjects.checkboxdePdCLoc);
    }


}

