package myProject.StepsDefinitions;

import config.web.WebDriverHelper;
import config.web.WebDriverProperties;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;

import lombok.extern.java.Log;
import myProject.web.Pages.OrangeHRMPage;
import myProject.web.Pages.PQ2Page;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.SkipException;

import java.io.IOException;


@Log
public class StepDefinitions extends WebDriverHelper {

    WebDriver driver = null;
    Scenario scenario = null;

    public StepDefinitions() {
        driver = Hooks.driver;
        scenario = Hooks.scenario;
        windowsHandle.put("main", driver.getWindowHandle());
    }

    PQ2Page pQ2Page = new PQ2Page();
    OrangeHRMPage orangeHRMPage = new OrangeHRMPage();
    WebDriverProperties wdp = new WebDriverProperties();


    @When("^all step definitions are implemented$")
    public void allStepDefinitionsAreImplemented() {
    }

    @Then("^the scenario passes$")
    public void theScenarioPasses() {
    }

    @Given("^The User fill username text box$")
    public void theUserFillUsernameTextBox() {
        pQ2Page.fillUsername(driver, "Admin");
    }

    @And("^The User fill password text box$")
    public void theUserFillPasswordTextBox() {
        pQ2Page.fillPassword(driver, "admin123");
    }

    @When("^The User clicks Login button$")
    public void theUserClicksLoginButton() {
        pQ2Page.clickLoginButton(driver);
    }


    @When("^the user is Logged in$")
    public void theUserIsLoggedIn() {
        pQ2Page.login(driver, wdp.getMainUserName(), wdp.getMainPassword());
    }

    @Then("^Verify the user is logged in$")
    public void verifyTheUserIsLoggedIn() {
        WebElement TituloElm = pQ2Page.theAdminUserIsLoggedIn(driver);
        Assert.assertNotNull(TituloElm, "El login fue incorrecto");
    }

    @Then("^The user go to System user list$")
    public void theUserGoToSystemUserList() {
        orangeHRMPage.goToSystemAdminUsers(driver);
    }

    @When("^Verify (.*?) user is present in the list$")
    public void verifyAdminUserIsPresentInTheList(String userName) {
        orangeHRMPage.getSystemUserList(driver, userName);
    }

    @And("^the Admin user is Logged in$")
    public void theAdminUserIsLoggedIn() {
        pQ2Page.theAdminUserIsLoggedIn(driver);
    }


    @And("^I saved a screenshot$")
    public void iSavedAScreenshot() throws IOException {
        takeScreenShot(driver, scenario);
    }


    //PQ2
    @When("^I am on the main page of the system$")
    public void elUsuarioCreaLaRequisicion() {
        pQ2Page.armarRequisicion(driver, "SILANES", "Prueba QA");
    }


    /*@When("I click on the hamburger menu")
    public void iClickOnTheHamburgerMenu() {
        pQ2Page.clickHamburgerMenu(driver);
    }*/

    @When("I select the {string} option")
    public void iSelectTheOption(String optionName) {
        if (optionName.equalsIgnoreCase("Mailboxes") || optionName.equalsIgnoreCase("Buzones")) {
            pQ2Page.selectBuzonOption(driver);
        } else {
            throw new SkipException("Opción de menú no implementada: " + optionName);
        }
    }

    @When("I use the search bar to type {string}")
    public void iUseTheSearchBarToType(String clientName) {
        pQ2Page.searchClient(driver, clientName);
    }

    @When("I select the client {string} from the results")
    public void iSelectTheClientFromTheResults(String clientName) {
        pQ2Page.selectClient(driver, clientName);
    }

    @When("I add comments in the corresponding field")
    public void iAddCommentsInTheField() {
        pQ2Page.writeComment(driver, "Prueba QA");
    }

    @And("I click the Agregar button")
    public void Buttonagregar(String buttonName) {
        if (buttonName.equalsIgnoreCase("agregar")) {
            pQ2Page.clickAgregar(driver);
        } else {
            throw new SkipException("Botón no implementado: " + buttonName);
        }
    }

    @When("I click the Send button")
    public void iClickTheButton(String buttonName) {
        if (buttonName.equalsIgnoreCase("Enviar")) {
            pQ2Page.clickEnviar(driver);
        } else {
            throw new SkipException("Botón no implementado: " + buttonName);
        }
    }

    //------------     Cotizar lo Cotizable      --------------

    @And("I select the Quote the Quotable module")
    public void iralmodulocotizar() {
        pQ2Page.clickCotizarLoCotizable(driver);
    }


    @And("I go to the requisition search bar")
    public void iGoToTheRequisitionSearchBar() {
        pQ2Page.searchClientInRequisitions(driver, wdp.getMainClient());
    }

    @And("I open the requisition card for SILANES")
    public void selectClientCard() {
        pQ2Page.selectClientCard(driver);
    }

    /*@And("I change the currency to MXN - Pesos")
    public void changeCurrencyToPesos() {
        pQ2Page.openCurrencySelector(driver);
        pQ2Page.selectPesosCurrency(driver);
    }*/

    @And("I select the requisition card")
    public void selectRequisitionCard() {
        pQ2Page.selectRequisitionCard(driver);
    }

    @And("I search for the product in the quoting section")
    public void searchProduct() {
        pQ2Page.searchProduct(driver, wdp.getProduct());
    }

    @And("I select the product")
    public void selectProduct() {
        pQ2Page.selectProduct(driver);
    }

    @And("I add the product to the cart")
    public void addToCart() {
        pQ2Page.addToCart(driver);
    }

    @And("I go to the cart")
    public void openCart() {
        pQ2Page.goToCart(driver);
    }

    @And("I submit the quotation")
    public void sendQuotation() {
        pQ2Page.sendQuotation(driver);
    }

    @And("I generate the PDF")
    public void confirmSendPdf() throws InterruptedException {
        pQ2Page.confirmSendPdf(driver);
    }

    @And("I send mail")
    public void iSendMail() throws InterruptedException {
        pQ2Page.iSendMail(driver);
    }
    //------------     Atender Cierre    ---------

    @And("I click on the Close Handling module")
    public void iralmoduloatendercierre() {
        pQ2Page.iralmoduloatendercierre(driver);
    }

    @And("I type SILANES in the client search bar")
    public void searchbyclientSILANES() {
        pQ2Page.searchbyclientSILANES(driver, wdp.getMainClient());
    }

    @And("I select the client SILANES")
    public void selectclienteatendercierre() {
        pQ2Page.selectclienteatendercierre(driver);
    }

    @And("I search for the card with the corresponding quotation number")
    public void selectcardforquotationnumber() throws InterruptedException {
        pQ2Page.selectcardforquotationnumber(driver);
    }

    @And("I search for the strategy to choose")
    public void searchstrategy() {
        pQ2Page.searchstrategy(driver);
    }

    @And("I select the Offensive strategy")
    public void selectoffensivestrategy() {
        pQ2Page.selectoffensivestrategy(driver);
    }

    @And("I select the Value-based selling tactic")
    public void selecttacticvaluebased() {
        pQ2Page.selecttacticvaluebased(driver);
    }

    @And("I enter the justification in the corresponding field")
    public void enterjustification() {
        pQ2Page.enterjustification(driver, wdp.getJustificación());
    }

    @And("I click the Accept button")
    public void acceptbuttoncoments() {
        pQ2Page.acceptbuttoncoments(driver);
    }

    @And("I click the Set Strategy button")
    public void setstrategybutton() {
        pQ2Page.setstrategybutton(driver);
    }


    //------------     Junta Diaria       -------------

    @Given("the user is Logged in as {string}")
    public void loginDperalta(String userKey) {
        pQ2Page.loginDperalta(driver, userKey);
    }

    @And("I go to the Daily Meeting module")
    public void iralmodulojuntadiaria() {
        pQ2Page.iralmodulojuntadiaria(driver);
    }

    @And("I select the salesperson")
    public void seleccionaralvendedor() {
        pQ2Page.seleccionaralvendedor(driver);
    }

    @And("I click on the search filter options")
    public void desplegarelfiltrodelbuscador() {
        pQ2Page.desplegarelfiltrodelbuscador(driver);
    }

    @And("I select the cliente option")
    public void seleccionarcliente() {
        pQ2Page.seleccionarcliente(driver);
    }

    @And("I type SILANES in the search bar")
    public void buscarsilanesenjd(){
        pQ2Page.buscarsilanesenjd(driver, wdp.getJustificación());
    }


    @And("I select the card with the quotation")
    public void seleccionartarjetaenJD(){
        pQ2Page.seleccionartarjetaenJD(driver);
    }

    @And("I publish the strategy using the Publish button")
    public void pblicarestrategiaJD(){
        pQ2Page.publicarestrategiaJD(driver);
    }


    //------------     Cerrar Oferta      -------------

    @And("I go to the Close Offer module")
    public void iralmodulocerraroferta(){
        pQ2Page.iralmodulocerraroferta(driver);
    }

    @And("I enter SILANES in the search bar")
    public void buscarclienteCO(){
        pQ2Page.buscarclienteCO(driver, wdp.getClienteRequisicion());
    }

    @And("I select the client's strategy by amount")
    public void seleccionarclienteCOLoc(){
        pQ2Page.seleccionarclienteCOLoc(driver);
    }

    @And("I validate that the correct card is shown and select it")
    public void checkboxpromesadecompra(){
        pQ2Page.checkboxpromesadecompra(driver);
    }



}
