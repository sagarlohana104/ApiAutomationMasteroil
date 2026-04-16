package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnectendpoints;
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

import javax.sound.sampled.Port;

public class AddCustomerSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getProvinceId() {
        return provinceId;
    }

    public void setProvinceId(String provinceId) {
        this.provinceId = provinceId;
    }

    public String getCustomerCode() {
        return customerCode;
    }

    public void setCustomerCode(String customerCode) {
        this.customerCode = customerCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCityId() {
        return cityId;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCustomerType() {
        return customerType;
    }

    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }

    public String getDistributerNames() {
        return distributerNames;
    }

    public void setDistributerNames(String distributerNames) {
        this.distributerNames = distributerNames;
    }

    private String  provinceId;
    private String customerCode;
    private String country;
    private String cityId;
    private String address;
    private String customerType;
    private String distributerNames;

    public String getListCustomerResponse() {
        return ListCustomerResponse;
    }

    public void setListCustomerResponse(String listCustomerResponse) {
        ListCustomerResponse = listCustomerResponse;
    }

    private String ListCustomerResponse;


    public String getAddCustomerResponse() {
        return AddCustomerResponse;
    }

    public void setAddCustomerResponse(String addCustomerResponse) {
        AddCustomerResponse = addCustomerResponse;
    }

    private String AddCustomerResponse;


    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    private String customerName;

    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }

    @Given("A user has logged in access with add customer")
    public void aUserHasLoggedInAccessWithAddCustomer() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintErrorLog(getJwtToken());

    }


    @And("Extract city id from city list")
    public void extractCityIdFromCityList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setCityId(GenericExtractorsValidators.extractFirstFieldFromList(
                NeuconnectFunction.ListCity(getJwtToken()),"data","data","id"
        ));
        PrintUtil.PrintSuccessLog("City id extract from list : " + getCityId());
    }

    @And("add customer with  payload")
    public void addCustomerWithPayload() {
        setCustomerCode(NameUtils.generateUniqueAlphanumericCode());
        setCustomerName(NameUtils.getUniqueName(""));
        setCountry("Pakistan");
        setAddress(NameUtils.generateUniqueAddress());
        setCustomerType("SubCustomer");
        setDistributerNames(NameUtils.getUniqueName(""));

    }

    @And("Call add customer api")
    public void callAddCustomerApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddCustomerResponse(NeuconnectFunction.AddCustomer(getJwtToken(),getCustomerCode(),getCustomerName(),getCountry(),getProvinceId(),getCityId(),getAddress(),getCustomerType(),getDistributerNames()));
        PrintUtil.PrintSuccessLog("Respoonse :"+getAddCustomerResponse());
    }

    @And("Call customer list api")
    public void callCustomerListApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListCustomerResponse(NeuconnectFunction.ListAllCustomer(getJwtToken()));
        PrintUtil.PrintSuccessLog("Response :"+getListCustomerResponse());

    }

    @And("isApiHandled is verified as {string} to test addCustomer")
    public void isapihandledIsVerifiedAsToTestAddCustomer(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test addCustomer")
    public void isrequestsuccessIsVerifiedAsToTestAddCustomer(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test addustomer")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddustomer(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddCustomerResponse(),scenario.getName());

    }

    @And("message is verified {string} to test addcustomer")
    public void messageIsVerifiedToTestAddcustomer(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddCustomerResponse(),scenario.getName());
    }

    @And("Extract province id from province list to test add customer")
    public void extractProvinceIdFromProvinceListToTestAddCustomer() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setProvinceId(GenericExtractorsValidators.extractFirstFieldFromList(
                NeuconnectFunction.ListAllProvinces(getJwtToken()),"data","data","id"
        ));
        PrintUtil.PrintSuccessLog("Province id extract " + getProvinceId());

    }
}
