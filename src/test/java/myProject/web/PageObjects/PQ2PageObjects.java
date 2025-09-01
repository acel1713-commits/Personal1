package myProject.web.PageObjects;
import org.openqa.selenium.By;

public class PQ2PageObjects {

    //Login del sistema
    public By userLoc = By.cssSelector("input[id='email']"); //ingresar emial
    public By passwordLoc = By.cssSelector("input[id='passwordInput']"); //ingresar password
    public By buttonLoginLoc = By.id("submit"); //boton login
    public By tituloLoc = By.cssSelector("app-header.ng-tns-c158-0.ng-star-inserted");

    //Buzones
    public By menuLoc = By.cssSelector("div.hamburgerMenu");
    public By buzonesLoc = By.xpath("//div[@class='title' and contains(normalize-space(.), 'Buzones')]");
    public By buscadorBuzonesLoc = By.id("search-input");
    public By clienteSILANESLoc = By.xpath("//label[@class='sender green-title ng-tns-c168-1' and contains(normalize-space(), 'SILANES')]");
    public By comentariosReqLoc = By.xpath("//label[contains(normalize-space(.), 'Requisición')]/following::input[@placeholder='Comentarios'][1]");
    public By botonAgregarLoc = By.cssSelector("button.button.active");
    public By botonEnviarLoc = By.cssSelector("button.button.active");

    //Cotizar lo cotizable
    public By botonMenu1Loc = By.xpath("(//div[contains(@class, 'hamburgerMenu')])[1]");
    public By cotizarlocotizableLoc = By.xpath("//div[@class='title' and contains(normalize-space(.), 'Cotizar lo cotizable')]");
    public By buscadorRequisicionesLoc = By.xpath("//input[contains(@class, 'buscar-input') and @placeholder='Cliente, Clasificación']");
    public By tarjetaSilanesLoc = By.xpath("//div[@class='name' and .//label[contains(normalize-space(.), 'SILANES')]]");
    public By monedadeCotizacionLoc = By.xpath("//label[normalize-space(.)='Moneda de Cotización']/following::div[@class='title'][1]");
    public By seleciondemonedaLoc = By.xpath("//label[contains(@class,'option-name') and normalize-space()='Pesos']");
    public By selectordeTarjetaLoc = By.xpath("//label[contains(@class, 'pqf-card-title') and contains(normalize-space(), '#1')]");
    public By buscadorCotizadorLoc = By.xpath("//input[@id='search-input' and @placeholder='Concepto, Marca, Catálogo, CAS']");
    public By selecciondeproductoLoc = By.xpath("//div[@id='internalItem' and .//div[contains(@class,'number-column')]//label[normalize-space(text())='1']]");
    public By agregarproductoLoc = By.xpath("//div[contains(@class, 'addToCar')]//button[normalize-space(text())='Agregar al carrito']");
    public By vercarritoLoc = By.xpath("//button[contains(text(), '(1) Partida') and contains(@class, 'active')]");
    public By enviarcotizacionLoc = By.xpath("//button[contains(text(), 'Enviar cotización') and contains(@class, 'send')]");
    public By reenviarLoc = By.xpath("//button[contains(text(), 'Reenviar cotización') and contains(@class, 'resend')]");
    public By enviarcotizacionpdfLoc = By.xpath("//button[label[normalize-space(.)='Aceptar']]");
    public By enviarmailalclienteLoc = By.xpath("//div[contains(@class, 'buttons-container')]//button[normalize-space(.)='Enviar']");


    //Atender Cierre
    public By atendercierreLoc = By.xpath("//div[@class='title']/label[normalize-space(text())='Atender cierre']");
    public By buscadoratendercierreLoc = By.xpath("//input[@id='search-input' and @placeholder='Cliente']");
    public By SeleccionarclienteLoc = By.xpath("//div[contains(@class, 'item')]//label[normalize-space(.)='SILANES']/ancestor::div[contains(@class, 'item')]");
    public By tarjetasilanes1Loc = By.xpath("//label[contains(@class, 'pqf-card-title') and contains(normalize-space(.), '070425-3779')]/ancestor::div[contains(@class, 'option')]");
    public By seleccionarestrategiaLoc = By.xpath("//div[contains(@class, 'title') and .//span[normalize-space(.)='Defensiva']]");
    public By SeleccionarofensivaLoc = By.xpath("//label[contains(@class, 'option-name') and normalize-space(text())='Ofensiva']");
    public By selecionarlatacticaLoc = By.xpath("//div[contains(@class,'padre')]//label[normalize-space(text())='Venta Por Valor']");
    public By justificacionestrategiaLoc = By.xpath("//textarea[@placeholder='Escribe Aquí']");
    public By aceptarcomentariosLoc = By.xpath("//textarea[@placeholder='Escribe Aquí']/following::button[normalize-space(.)='Aceptar']");
    public By establecerestrategiaLoc = By.xpath("//div[contains(@class, 'button-save')]//button[normalize-space(.)='Establecer']");

    //Junta Diaria
    public By juntadiariaLoc = By.xpath("//div[@class='title']/label[normalize-space(.)='Junta diaria']");
    public By buscadorjuntadiariaLoc = By.xpath("//input[@id='search-input' and @placeholder='Escribe Aquí']");
    public By seleccionarEVILoc = By.xpath("//div[@class='name']/label[normalize-space(.)='Gloria Stephanie Cruz Cruz']");
    public By selecionarestrategiaLoc = By.xpath("(//div[@class='label']/label[normalize-space(.)='Estrategia'])[2]");
    public By seleccionarclientedelalistaLoc = By.xpath("//label[normalize-space(.)='Cliente']");
    public By buscardorclientesilanesLoc = By.xpath("//input[@placeholder='Escribe Aquí']");
    public By seleccionartarjetajdLoc = By.xpath("//div[@class='info' and .//label[contains(normalize-space(), ' SILANES')]]");
    public By publicarestrategia = By.xpath("//div[contains(@class, 'button-save')]/button[normalize-space(text())='Publicar']");

    //Cerrar Oferta
    public By cerrarofertaLoc = By.xpath("//div[@class='title']/label[normalize-space(.)='Cerrar oferta']");
    public By buscadorcerrarofertaLoc = By.xpath("//input[@id='search-input' and @placeholder='Cliente, Estrategia']");
    public By seleccionarclienteCOLoc = By.xpath("//label[normalize-space(.)='SILANES']/parent::div[@class='content']");
    public By checkboxdePdCLoc = By.xpath("//label[normalize-space(.)='Promesa de Compra']/following-sibling::app-check-box//div[contains(@class, 'checkbox-multicolor')]");
    public By botonresumirCOLoc = By.xpath("//button[normalize-space(.)='Resumir' and contains(@class, 'active')]");
    public By pestañapromesadecompra = By.xpath("//div[contains(@class, 'tab')]//label[contains(@class, 'title') and contains(normalize-space(.), 'PROMESA DE COMPRA')]");
    public By checkboxdelaspartidasLoc = By.xpath("//label[normalize-space()='Partidas']/following::div[contains(@class,'checkbox')][1]");
    //public By
    //public By
    public By escribirjustificacionLoc = By.xpath("//input[@formcontrolname='genericInput' and @placeholder='Escribe Aquí']");
    public By botonpromesaDecompraLoc = By.xpath("//button[normalize-space(.)='Promesa de Compra' and contains(@class, 'active')]");
    public By botonregresarLoc = By.xpath("//button[normalize-space(.)='Regresar']");
    public By botonverresumenLoc = By.xpath("//button[normalize-space(.)='Ver resumen (1)']");
    public By botonaceptarCOLoc = By.xpath("//button[normalize-space(.)='Aceptar']");





}
