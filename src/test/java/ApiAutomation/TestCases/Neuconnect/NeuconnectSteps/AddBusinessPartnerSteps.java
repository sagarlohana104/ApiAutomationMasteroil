package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.Utils.Asserts.AssertUtils;
import ApiAutomation.Neuconnect.Utils.Credentials;
import ApiAutomation.Neuconnect.Utils.NameUtils;
import ApiAutomation.Neuconnect.Utils.PortUtils;
import ApiAutomation.Neuconnect.Utils.PrintUtil;
import ApiAutomation.Neuconnect.Utils.env.envConfig;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.PrimitiveIterator;

public class AddBusinessPartnerSteps {
    public String getJwtToken() {
        return JwtToken;
    }

    public void setJwtToken(String jwtToken) {
        JwtToken = jwtToken;
    }

    private String JwtToken;

    public String getVendorCode() {
        return vendorCode;
    }

    public void setVendorCode(String vendorCode) {
        this.vendorCode = vendorCode;
    }

    public String getVendorName() {
        return vendorName;
    }

    public void setVendorName(String vendorName) {
        this.vendorName = vendorName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String vendorCode;
    private String vendorName;
    private String type;

    public String getAddCustomerResponse() {
        return addCustomerResponse;
    }

    public void setAddCustomerResponse(String addCustomerResponse) {
        this.addCustomerResponse = addCustomerResponse;
    }

    private String addCustomerResponse;
    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }







    @Given("a user is logged in with access to Add business partner and vendor")
    public void aUserIsLoggedInWithAccessToAddBusinessPartnerAndVendor() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @When("add customer with valid payload")
    public void addCustomerWithValidPayload() {
        setVendorCode(NameUtils.getUniqueName(""));
        setVendorName(NameUtils.getUniqueName(""));
        setType("Customer");
    }

    @Then("call add customer api")
    public void callAddCustomerApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddCustomerResponse(NeuconnectFunction.AddBusinessPartnerandVendor(getJwtToken(),getVendorCode(),getVendorName(),getType()));
        PrintUtil.PrintSuccessLog(getAddCustomerResponse());
    }

    @And("isApiHandled is verified as {string} to add Customer")
    public void isapihandledIsVerifiedAsToAddCustomer(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to add cutsomer")
    public void isrequestsuccessIsVerifiedAsToAddCutsomer(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test add customer")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddCustomer(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @And("message is verified {string} to test add customer")
    public void messageIsVerifiedToTestAddCustomer(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @When("add vendor with valid payload")
    public void addVendorWithValidPayload() {
        setVendorCode(NameUtils.getUniqueName(""));
        setVendorName(NameUtils.getUniqueName(""));
        setType("vendor");
    }
}
