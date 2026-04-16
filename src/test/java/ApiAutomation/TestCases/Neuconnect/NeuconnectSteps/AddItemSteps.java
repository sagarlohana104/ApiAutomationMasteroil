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

public class AddItemSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getProductCategory() {
        return productCategory;
    }

    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }



    public String getCartonSize() {
        return cartonSize;
    }

    public void setCartonSize(String cartonSize) {
        this.cartonSize = cartonSize;
    }

    public String getUom() {
        return uom;
    }

    public void setUom(String uom) {
        this.uom = uom;
    }

    public String getSubUOM() {
        return subUOM;
    }

    public void setSubUOM(String subUOM) {
        this.subUOM = subUOM;
    }



    private String itemCode;
    private String  itemName;
    private String productCategory;



    private int canQTY;
    private String cartonSize;
    private String uom;
    private String subUOM;


    public int getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(int groupCode) {
        this.groupCode = groupCode;
    }

    private int groupCode;

    public String getAddItemResponse() {
        return addItemResponse;
    }

    public void setAddItemResponse(String addItemResponse) {
        this.addItemResponse = addItemResponse;
    }

    private String addItemResponse;


    public int getLitres() {
        return litres;
    }

    public void setLitres(int litres) {
        this.litres = litres;
    }

    public int getCanQTY() {
        return canQTY;
    }

    public void setCanQTY(int canQTY) {
        this.canQTY = canQTY;
    }

    private int litres;
    private Scenario scenario;

    @Before
    public void BeforeScenario(Scenario scenario){
        this.scenario=scenario;
    }


    @Given("A user has logged in access with add item")
    public void aUserHasLoggedInAccessWithAddItem() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @And("add item with payload")
    public void addItemWithPayload() {
        setItemCode(NameUtils.generateUniqueAlphanumericCode());  // e.g. "Qyg43"
        setItemName(NameUtils.getUniqueName(""));                  // e.g. "_20260330_132855"
        setProductCategory("TURBO PLUS");                          // match real data
        setLitres(4);                                              // int, match real data
        setCanQTY(4);                                              // int, match real data
        setCartonSize("4X4");                                      // match real data
        setUom("LTR");                                             // match real data
        setSubUOM("CAN");                                          // match real data
        setGroupCode(101);                                         //  int, real valid groupCode
    }

    @And("Call add item api")
    public void callAddItemApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddItemResponse(NeuconnectFunction.AddItem(getJwtToken(),getItemCode(),getItemName(),getProductCategory(),getLitres(),getCanQTY(),getCartonSize(),getUom(),getSubUOM(),getGroupCode()));
        setAddItemResponse(getAddItemResponse());

    }

    @And("isApiHandled is verified as {string} to test addItem")
    public void isapihandledIsVerifiedAsToTestAddItem(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddItemResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test addItem")
    public void isrequestsuccessIsVerifiedAsToTestAddItem(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddItemResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test addItem")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddItem(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddItemResponse(),scenario.getName());
    }

    @And("message is verified {string} to test addItem")
    public void messageIsVerifiedToTestAddItem(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddItemResponse(),scenario.getName());
    }


}
