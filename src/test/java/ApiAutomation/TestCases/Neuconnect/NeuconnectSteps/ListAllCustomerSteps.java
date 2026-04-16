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

public class ListAllCustomerSteps {

    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;
    private Scenario scenario;

    @Before
    public void beforescenario(Scenario scenario){
        this.scenario=scenario;
    }

    public String getListAllCustomerResponse() {
        return ListAllCustomerResponse;
    }

    public void setListAllCustomerResponse(String listAllCustomerResponse) {
        ListAllCustomerResponse = listAllCustomerResponse;
    }

    private String ListAllCustomerResponse;


    @Given("a user is logged in with access to list customer")
    public void aUserIsLoggedInWithAccessToListCustomer() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());

    }

    @When("call list all customer api")
    public void callListAllCustomerApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListAllCustomerResponse(NeuconnectFunction.ListAllCustomer(getJwtToken()));
        PrintUtil.PrintSuccessLog(getListAllCustomerResponse());

    }

    @And("isApiHandled is verified as {string} to list all customer")
    public void isapihandledIsVerifiedAsToListAllCustomer(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListAllCustomerResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to list all customer")
    public void isrequestsuccessIsVerifiedAsToListAllCustomer(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListAllCustomerResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test list call customer")
    public void statuscodeIsVerifiedAsStatusCodeToTestListCallCustomer(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListAllCustomerResponse(),scenario.getName());
    }

    @And("message is verified {string} to test list all customer")
    public void messageIsVerifiedToTestListAllCustomer(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListAllCustomerResponse(),scenario.getName());
    }
}
