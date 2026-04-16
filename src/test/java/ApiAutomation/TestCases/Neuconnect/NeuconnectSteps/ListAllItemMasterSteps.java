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

public class ListAllItemMasterSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getListAllItemResponse() {
        return ListAllItemResponse;
    }

    public void setListAllItemResponse(String listAllItemResponse) {
        ListAllItemResponse = listAllItemResponse;
    }

    private String ListAllItemResponse;
    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }

    @Given("A user has logged into the system")
    public void Auserhasloggedintothesystem(){
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @When("the user calls the listAllItemMaster API")
    public void theUserCallsTheListAllItemMasterAPI() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListAllItemResponse(NeuconnectFunction.ListAllItem(getJwtToken()));
        PrintUtil.PrintSuccessLog(getListAllItemResponse());
    }

    @And("isApiHandled should be {string} to test all item list")
    public void isapihandledShouldBeToTestAllItemList(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListAllItemResponse(),scenario.getName());
    }

    @And("isRequestSuccess should be {string} to test all item list")
    public void isrequestsuccessShouldBeToTestAllItemList(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListAllItemResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test all item list")
    public void statuscodeIsVerifiedAsStatusCodeToTestAllItemList(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListAllItemResponse(),scenario.getName());
    }

    @And("message is verified {string} to test all item list")
    public void messageIsVerifiedToTestAllItemList(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListAllItemResponse(),scenario.getName());
    }
}
