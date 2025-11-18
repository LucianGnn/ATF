package stepDefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lombok.Getter;

import static Actions.Action.*;
import static Util.WaitUntil.waitUntil;
import static stepDefinition.AbstractStepDef.driver;
import static stepDefinition.AbstractStepDef.loginPageUrl;

public class LoginFunctionality extends AbstractStepDef{

    @Given("user insert username")
    public void InsertUsername(){
        navigate(loginPageUrl, driver);
        waitUntil(3);
        sendKey(loginPage.getUsernameField(), "Admin");

    }
    @And("user insert password")
    public void InsertPassword(){
        sendKey(loginPage.getPasswordField(), "admin123");
        isDisplayed(loginPage.getPasswordField());
        waitUntil(3);
    }


    @When("user clicks on Login button")
    public void clickLoginButton(){
        click(loginPage.getSubmitButton(), 1);
        waitUntil(5);

    }
    @Then("user is redirect to homepage")
    public void redirectToHomepage(){
        click(loginPage.getHomePageBtn(), 1);
        waitUntil(5);

    }
    @And("user clicks on Logout button")
    public void clickLogoutButton(){

    }
//    @And("user insert username")
//    public void InsertUsername(){
//
//    }
}
