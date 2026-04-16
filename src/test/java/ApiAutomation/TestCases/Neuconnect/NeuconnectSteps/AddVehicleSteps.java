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

import javax.xml.transform.sax.SAXResult;
import java.util.PrimitiveIterator;

public class AddVehicleSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getVehicleTypeId() {
        return VehicleTypeId;
    }

    public void setVehicleTypeId(String vehicleTypeId) {
        VehicleTypeId = vehicleTypeId;
    }

    private String VehicleTypeId;



    private String contractorId;

    public String getDriverID() {
        return driverID;
    }

    public void setDriverID(String driverID) {
        this.driverID = driverID;
    }

    private String driverID;

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCapacity() {
        return capacity;
    }

    public void setCapacity(String capacity) {
        this.capacity = capacity;
    }



    public String getTransportMode() {
        return transportMode;
    }

    public void setTransportMode(String transportMode) {
        this.transportMode = transportMode;
    }

    public String getDriverIds() {
        return driverIds;
    }

    public void setDriverIds(String driverIds) {
        this.driverIds = driverIds;
    }

    private String  vehicleNumber;
    private String description;
    private String vehicleTypeId;
    private String capacity;

    public String getContractorId() {
        return contractorId;
    }

    public void setContractorId(String contractorId) {
        this.contractorId = contractorId;
    }

    private String transportMode;
    private String driverIds;



    private Scenario scenario;

    @Before
    public void beforescenario(Scenario scenario){
        this.scenario=scenario;
    }


    public String getAddVehicleResponse() {
        return addVehicleResponse;
    }

    public void setAddVehicleResponse(String addVehicleResponse) {
        this.addVehicleResponse = addVehicleResponse;
    }

    private String addVehicleResponse;













    @Given("A user has logged in access with add vehicle")
    public void aUserHasLoggedInAccessWithAddVehicle() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @And("Extract vehicle type id from vehicle type list")
    public void extractVehicleTypeIdFromVehicleTypeList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
       setVehicleTypeId(GenericExtractorsValidators.extractFirstFieldFromList(
               NeuconnectFunction.ListAllVehicleTypes(getJwtToken()),"data","data","id"
       ));
    }

    @And("Extract contractor id from contractor list")
    public void extractContractorIdFromContractorList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setContractorId(GenericExtractorsValidators.extractFirstFieldFromList(
                NeuconnectFunction.ListAllContractors(getJwtToken()),"data","data","id"
        ));
        PrintUtil.PrintSuccessLog("contractor id extract from list"+  getContractorId());


    }

    @And("Extract driver id from driver list")
    public void extractDriverIdFromDriverList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setDriverID(GenericExtractorsValidators.extractFirstFieldFromList(
                NeuconnectFunction.ListAllDrivers(getJwtToken()),"data","data","id"

        ));
        PrintUtil.PrintSuccessLog("Extact driver id from list " + getDriverID());

    }

    @And("add vehicle with payload")
    public void addVehicleWithPayload() {
        setVehicleNumber(NameUtils.generateUniqueAlphanumericCode());
        setDescription(NameUtils.generateRandomCarName());
        setCapacity("4");
        setTransportMode("ContractorVehicle");
    }

    @And("Call add vehicle api")
    public void callAddVehicleApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddVehicleResponse(NeuconnectFunction.AddVehicle(getJwtToken(),getVehicleNumber(),getDescription(),getVehicleTypeId(),getCapacity(),getContractorId(),getTransportMode(),getDriverID()));
        PrintUtil.PrintSuccessLog(getAddVehicleResponse());

    }

    @And("isApiHandled is verified as {string} to test addVehicle")
    public void isapihandledIsVerifiedAsToTestAddVehicle(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddVehicleResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test addVehicle")
    public void isrequestsuccessIsVerifiedAsToTestAddVehicle(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddVehicleResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test addVehicle")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddVehicle(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddVehicleResponse(),scenario.getName());
    }

    @And("message is verified {string} to test addVehicle")
    public void messageIsVerifiedToTestAddVehicle(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddVehicleResponse(),scenario.getName());
    }
}
