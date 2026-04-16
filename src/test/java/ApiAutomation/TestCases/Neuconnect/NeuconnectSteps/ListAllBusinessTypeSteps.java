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
import org.hibernate.query.sql.internal.ParameterRecognizerImpl;

import java.util.List;

public class ListAllBusinessTypeSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;
    private Scenario scenario;

    public String getListAllBusinessTypeResponse() {
        return ListAllBusinessTypeResponse;
    }

    public void setListAllBusinessTypeResponse(String listAllBusinessTypeResponse) {
        ListAllBusinessTypeResponse = listAllBusinessTypeResponse;
    }

    private String ListAllBusinessTypeResponse;


    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario= scenario;
    }

    @Given("A user has logged in access with list all business type")
    public void aUserHasLoggedInAccessWithListAllBusinessType() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }


    @When("call list all business partner to user api")
    public void callListAllBusinessPartnerToUserApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListAllBusinessTypeResponse(NeuconnectFunction.ListAllBusinessPartnersByType(getJwtToken(),"customer"));
        PrintUtil.PrintSuccessLog(getListAllBusinessTypeResponse());
    }

    @And("isApiHandled is verified as {string} list all business type")
    public void isapihandledIsVerifiedAsListAllBusinessType(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListAllBusinessTypeResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to list all business type")
    public void isrequestsuccessIsVerifiedAsToListAllBusinessType(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListAllBusinessTypeResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test list all business type")
    public void statuscodeIsVerifiedAsStatusCodeToTestListAllBusinessType(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListAllBusinessTypeResponse(),scenario.getName());
    }

    @And("message is verified {string} to test list all business type")
    public void messageIsVerifiedToTestListAllBusinessType(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListAllBusinessTypeResponse(),scenario.getName());
    }
}
