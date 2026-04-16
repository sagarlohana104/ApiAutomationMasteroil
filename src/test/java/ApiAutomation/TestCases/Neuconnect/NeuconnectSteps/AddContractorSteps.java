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

import javax.sound.sampled.Port;

public class AddContractorSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getContractorerName() {
        return contractorerName;
    }

    public void setContractorerName(String contractorerName) {
        this.contractorerName = contractorerName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    private String contractorerName;
    private String address;
    private String city;
    private String country;
    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }

    public String getAddContractorResponse() {
        return addContractorResponse;
    }

    public void setAddContractorResponse(String addContractorResponse) {
        this.addContractorResponse = addContractorResponse;
    }

    private String addContractorResponse;


    @Given("A user has logged in access with add contractor")
    public void aUserHasLoggedInAccessWithAddContractor() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @And("add contractor with payload")
    public void addContractorWithPayload() {
        setContractorerName(NameUtils.getUniqueName(""));
        setAddress(NameUtils.generateUniqueAddress());
        setCity(NameUtils.getUniqueName(""));
        setCountry("Pakistan");

    }

    @And("Call add contractor api")
    public void callAddContractorApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddContractorResponse(NeuconnectFunction.AddContractor(getJwtToken(),getContractorerName(),getAddress(),getCity(),getCountry()));
        PrintUtil.PrintSuccessLog("Response"+getAddContractorResponse());

    }

    @And("isApiHandled is verified as {string} to test addContractor")
    public void isapihandledIsVerifiedAsToTestAddContractor(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddContractorResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test addContractor")
    public void isrequestsuccessIsVerifiedAsToTestAddContractor(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddContractorResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test addContractor")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddContractor(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddContractorResponse(),scenario.getName());
    }

    @And("message is verified {string} to test addContractor")
    public void messageIsVerifiedToTestAddContractor(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddContractorResponse(),scenario.getName());
    }
}
