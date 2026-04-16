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

public class ListAllVehicleTypesSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;


    public String getListAllVehicleType() {
        return ListAllVehicleType;
    }

    public void setListAllVehicleType(String listAllVehicleType) {
        ListAllVehicleType = listAllVehicleType;
    }

    private String ListAllVehicleType;
    private Scenario scenario;

    @Before
    public void BeforeScenario(Scenario scenario){
        this.scenario=scenario;
    }

    @Given("A user has logged in access with list vehicle types")
    public void aUserHasLoggedInAccessWithListVehicleTypes() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @When("Call list all vehicle types api")
    public void callListAllVehicleTypesApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListAllVehicleType(NeuconnectFunction.ListAllVehicleTypes(getJwtToken()));
        PrintUtil.PrintSuccessLog(getListAllVehicleType());

    }

    @And("isApiHandled is verified as {string} to test listVehicleTypes")
    public void isapihandledIsVerifiedAsToTestListVehicleTypes(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListAllVehicleType(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test listVehicleTypes")
    public void isrequestsuccessIsVerifiedAsToTestListVehicleTypes(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListAllVehicleType(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test listVehicleTypes")
    public void statuscodeIsVerifiedAsStatusCodeToTestListVehicleTypes(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListAllVehicleType(),scenario.getName());
    }

    @And("message is verified {string} to test listVehicleTypes")
    public void messageIsVerifiedToTestListVehicleTypes(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListAllVehicleType(),scenario.getName());
    }
}
