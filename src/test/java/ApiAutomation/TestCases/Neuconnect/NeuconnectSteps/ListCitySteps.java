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
import org.apache.xmlbeans.impl.xb.xsdschema.Public;

public class ListCitySteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getListcityResponse() {
        return ListcityResponse;
    }

    public void setListcityResponse(String listcityResponse) {
        ListcityResponse = listcityResponse;
    }

    private String ListcityResponse;
    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario= scenario;
    }


    @Given("A user has logged in access with list city")
    public void aUserHasLoggedInAccessWithListCity() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintErrorLog(getJwtToken());
    }

    @When("List city api called")
    public void listCityApiCalled() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListcityResponse(NeuconnectFunction.ListCity(getJwtToken()));
        PrintUtil.PrintSuccessLog(getListcityResponse());
    }

    @And("isApiHandled is verified as {string} to test ListCity")
    public void isapihandledIsVerifiedAsToTestListCity(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListcityResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test listCity")
    public void isrequestsuccessIsVerifiedAsToTestListCity(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListcityResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test list city")
    public void statuscodeIsVerifiedAsStatusCodeToTestListCity(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListcityResponse(),scenario.getName());
    }

    @And("message is verified {string} to test list city")
    public void messageIsVerifiedToTestListCity(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0, getListcityResponse(),scenario.getName());
    }
}
