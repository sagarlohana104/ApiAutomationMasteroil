package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.Utils.Asserts.AssertUtils;
import ApiAutomation.Neuconnect.Utils.Credentials;
import ApiAutomation.Neuconnect.Utils.PortUtils;
import ApiAutomation.Neuconnect.Utils.PrintUtil;
import ApiAutomation.Neuconnect.Utils.env.envConfig;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class ListUserSteps {

    private Scenario scenario;
    private String listUserResponse;
    private String jwtToken;

    @Before
    public void beforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    public String getListUserResponse() {
        return listUserResponse;
    }

    public void setListUserResponse(String listUserResponse) {
        this.listUserResponse = listUserResponse;
    }

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    // ========================= VALID ACCESS =========================

    @Given("A user has logged in access with list user")
    public void aUserHasLoggedInAccessWithListUser() {
        String token = AuthGenerics.getJwtToken(
                Login.login(Credentials.SuperAdminEmail, Credentials.SuperAdminPass)
        );
        setJwtToken(token);
        PrintUtil.PrintSuccessLog("TOKEN: " + token);
    }

    // ========================= NO PERMISSION (403) =========================

    @Given("a user is logged in without access to list user api")
    public void aUserIsLoggedInWithoutAccessToListUserApi() {
        String token = AuthGenerics.getJwtToken(
                Login.loginViewer(Credentials.userEmail, Credentials.userPass)
        );
        setJwtToken(token);   // 🔴 very important
        PrintUtil.PrintSuccessLog("TOKEN (NO ACCESS): " + token);
    }

    // ========================= INVALID TOKEN (401) =========================

    @Given("a user is logged in with invalid token to test list user")
    public void aUserIsLoggedInWithInvalidTokenToTestListUser() {
        setJwtToken(""); // invalid token
        PrintUtil.PrintSuccessLog("INVALID TOKEN USED");
    }

    // ========================= CALL API =========================

    @When("List user api called")
    public void listUserApiCalled() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListUserResponse(
                NeuconnectFunction.ListUsers(getJwtToken())
        );
        PrintUtil.PrintSuccessLog("RESPONSE: " + getListUserResponse());
    }

    // ========================= ASSERTIONS =========================

    @And("isApiHandled is verified as {string} to test ListUser")
    public void isApiHandledIsVerifiedAsToTestListUser(String expected) {
        AssertUtils.verifiesToReceiveIsApiHandled(expected, getListUserResponse(), scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test listUser")
    public void isRequestSuccessIsVerifiedAsToTestListUser(String expected) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(expected, getListUserResponse(), scenario.getName());
    }

    @And("statusCode is verified as {int} to test list user")
    public void statusCodeIsVerifiedAsToTestListUser(int expectedStatus) {
        AssertUtils.verifiesToReceiveStatusCode(expectedStatus, getListUserResponse(), scenario.getName());
    }

    @And("message is verified {string} to test list user")
    public void messageIsVerifiedToTestListUser(String expectedMessage) {
        AssertUtils.verifiesToReceiveMessage(expectedMessage, getListUserResponse(), scenario.getName());
    }
}