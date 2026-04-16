package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.Utils.Api.GenericExtractorsValidators;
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

public class AddDriverSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

    private String  firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private String licenseNumber;
    private String transportMode;
    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }

    public String getContractorId() {
        return ContractorId;
    }

    public void setContractorId(String contractorId) {
        ContractorId = contractorId;
    }

    private String ContractorId;

    public String getAddDriverResponse() {
        return addDriverResponse;
    }

    public void setAddDriverResponse(String addDriverResponse) {
        this.addDriverResponse = addDriverResponse;
    }

    private String addDriverResponse;


    @Given("A user has logged in access with add driver")
    public void Auserhasloggedinaccesswithadddriver(){
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }


    @And("Extract contractor id from contractor list to test add driver")
    public void extractContractorIdFromContractorListToTestAddDriver() {
        setContractorId(GenericExtractorsValidators.extractFirstFieldFromList(
                NeuconnectFunction.ListAllContractors(getJwtToken()),"data","data","id"
        ));
        PrintUtil.PrintErrorLog("Extract contract id from list " + getContractorId());

    }

    @And("add driver with payload")
    public void addDriverWithPayload() {
        setFirstName(NameUtils.getUniqueName(""));
        setLastName(NameUtils.getUniqueName(""));
        setEmail(NameUtils.generateUniqueEmail());
        setPhone(NameUtils.generateUniquePhoneNumber());
        setAddress(NameUtils.generateUniqueAddress());
        setLicenseNumber(NameUtils.generateUniqueAlphanumericCode());
        setTransportMode("ContractorVehicle");
    }

    @And("Call add driver api")
    public void callAddDriverApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddDriverResponse(NeuconnectFunction.AddDriver(getJwtToken(),getFirstName(),getLastName(),getEmail(),getPhone(),getAddress(),getLicenseNumber(),getTransportMode(),getContractorId()));
        PrintUtil.PrintLog("Response " + getAddDriverResponse());
    }

    @And("isApiHandled is verified as {string} to test addDriver")
    public void isapihandledIsVerifiedAsToTestAddDriver(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddDriverResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test addDriver")
    public void isrequestsuccessIsVerifiedAsToTestAddDriver(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddDriverResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test addDriver")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddDriver(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddDriverResponse(),scenario.getName());
    }

    @And("message is verified {string} to test addDriver")
    public void messageIsVerifiedToTestAddDriver(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddDriverResponse(),scenario.getName());
    }
}
