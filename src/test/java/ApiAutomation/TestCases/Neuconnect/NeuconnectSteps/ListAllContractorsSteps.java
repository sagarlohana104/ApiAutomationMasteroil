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
import org.junit.BeforeClass;

public class ListAllContractorsSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getListAllContractorResponse() {
        return ListAllContractorResponse;
    }

    public void setListAllContractorResponse(String listAllContractorResponse) {
        ListAllContractorResponse = listAllContractorResponse;
    }

    private String ListAllContractorResponse;
    private Scenario scenario;


    @Before
    public void BeforeScenario(Scenario scenario){
        this.scenario=scenario;

    }


    @Given("A user has logged in access with list contractors")
    public void Auserhasloggedinaccesswithlistcontractor(){
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @When("Call list all contractors api")
    public void callListAllContractorsApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListAllContractorResponse(NeuconnectFunction.ListAllContractors(getJwtToken()));
        PrintUtil.PrintSuccessLog(getListAllContractorResponse());

    }

    @And("isApiHandled is verified as {string} to test listAllContractors")
    public void isapihandledIsVerifiedAsToTestListAllContractors(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListAllContractorResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test listAllContractors")
    public void isrequestsuccessIsVerifiedAsToTestListAllContractors(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListAllContractorResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test listAllContractors")
    public void statuscodeIsVerifiedAsStatusCodeToTestListAllContractors(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListAllContractorResponse(),scenario.getName());
    }

    @And("message is verified {string} to test listAllContractors")
    public void messageIsVerifiedToTestListAllContractors(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListAllContractorResponse(),scenario.getName());
    }
}
