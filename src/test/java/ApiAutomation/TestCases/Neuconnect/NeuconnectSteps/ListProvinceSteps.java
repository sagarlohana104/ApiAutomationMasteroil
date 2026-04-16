package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.Utils.Asserts.AssertUtils;
import ApiAutomation.Neuconnect.Utils.Credentials;
import ApiAutomation.Neuconnect.Utils.PrintUtil;
import ApiAutomation.Neuconnect.Utils.env.envConfig;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class ListProvinceSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getListProvinceResponse() {
        return ListProvinceResponse;
    }

    public void setListProvinceResponse(String listProvinceResponse) {
        ListProvinceResponse = listProvinceResponse;
    }

    private String ListProvinceResponse;
    private Scenario scenario;

    @Before
    public void BeforeScenario(Scenario scenario){
        this.scenario=scenario;
    }


    @Given("A user has logged in access with list province")
    public void aUserHasLoggedInAccessWithListProvince() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());

    }

    @When("List province api called")
    public void listProvinceApiCalled() {
        setListProvinceResponse(NeuconnectFunction.ListAllProvinces(getJwtToken()));
        PrintUtil.PrintErrorLog(getListProvinceResponse());

    }

    @And("isApiHandled is verified as {string} to test ListProvince")
    public void isapihandledIsVerifiedAsToTestListProvince(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListProvinceResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test listProvince")
    public void isrequestsuccessIsVerifiedAsToTestListProvince(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListProvinceResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test list province")
    public void statuscodeIsVerifiedAsStatusCodeToTestListProvince(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListProvinceResponse(),scenario.getName());
    }

    @And("message is verified {string} to test list province")
    public void messageIsVerifiedToTestListProvince(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListProvinceResponse(),scenario.getName());
    }
}
