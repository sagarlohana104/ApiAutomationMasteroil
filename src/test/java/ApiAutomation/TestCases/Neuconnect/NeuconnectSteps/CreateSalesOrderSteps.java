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
import io.restassured.path.json.JsonPath;

public class CreateSalesOrderSteps {


    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;       // user token

    public String getUserToken() {
        return UserToken;
    }

    public void setUserToken(String userToken) {
        UserToken = userToken;
    }

    private String UserToken;     // ✅ add this

    public String getCustomerReferenceId() {
        return customerReferenceId;
    }

    public void setCustomerReferenceId(String customerReferenceId) {
        this.customerReferenceId = customerReferenceId;
    }

    private String customerReferenceId;

    public String getWarehouseCode() {
        return warehouseCode;
    }

    public void setWarehouseCode(String warehouseCode) {
        this.warehouseCode = warehouseCode;
    }

    private String warehouseCode;
    private String itemCode;
    private String barCode;
    private String binCode;
    private String uoM;
    private String deliveryDate;
    private String addSalesOrder;

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getBarCode() {
        return barCode;
    }

    public void setBarCode(String barCode) {
        this.barCode = barCode;
    }

    public String getBinCode() {
        return binCode;
    }


    public void setBinCode(String binCode) {
        this.binCode = binCode;
    }

    public String getUoM() {
        return uoM;
    }

    public void setUoM(String uoM) {
        this.uoM = uoM;
    }

    public String getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(String deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getAddSalesOrder() {
        return addSalesOrder;
    }

    public void setAddSalesOrder(String addSalesOrder) {
        this.addSalesOrder = addSalesOrder;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    private int quantity;
    private Scenario scenario;

    public String getCreateSalesorderresp() {
        return CreateSalesorderresp;
    }

    public void setCreateSalesorderresp(String createSalesorderresp) {
        CreateSalesorderresp = createSalesorderresp;
    }

    private String CreateSalesorderresp;


    @Before
    public void BeforeScenario(Scenario scenario) {
        this.scenario = scenario;
    }

    // ✅ Only ONE @Given method - remove the duplicate
    @Given("A user has logged in access with create sales order")
    public void aUserHasLoggedInAccessWithCreateSalesOrder() {
        // Admin token for list APIs
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));

        // User token for create sales order
       setUserToken(AuthGenerics.getJwtToken(Login.login(Credentials.userEmail,Credentials.userPass)));


        PrintUtil.PrintSuccessLog("Admin Token: " + getJwtToken());
        PrintUtil.PrintSuccessLog("User Token: " + getUserToken());
    }
    @And("Extract Customer code from list all customer api")
    public void extractCustomerCodeFromListAllCustomerApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));

        String rawResponse = NeuconnectFunction.ListAllCustomer(getJwtToken());

        // ✅ Direct JsonPath — bypasses getLastIndexDetail completely
        setCustomerReferenceId(JsonPath.from(rawResponse)
                .getString("data.data[0].customerCode"));

        PrintUtil.PrintSuccessLog("Customer code: " + getCustomerReferenceId());
    }

    @And("Extract warehouse code from warehouse list")
    public void extractWarehouseCodeFromWarehouseList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));

        String rawResponse = NeuconnectFunction.ListAllWarehouses(getJwtToken());

        // ✅ Warehouse response: data.data[0].whsCode
        setWarehouseCode(JsonPath.from(rawResponse)
                .getString("data.data[0].whsCode"));

        PrintUtil.PrintSuccessLog("Warehouse code: " + getWarehouseCode());
    }

    @And("Item code extract from item list")
    public void itemCodeExtractFromItemList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));

        String rawResponse = NeuconnectFunction.ListAllItem(getJwtToken());

        // ✅ Item response: data.items[0].itemCode (NOT data.data!)
        setItemCode(JsonPath.from(rawResponse)
                .getString("data.items[0].itemCode"));

        PrintUtil.PrintSuccessLog("Item code: " + getItemCode());
    }



    @And("isApiHandled is verified as {string} to test createSalesOrder")
    public void isapihandledIsVerifiedAsToTestCreateSalesOrder(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getCreateSalesorderresp(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test createSalesOrder")
    public void isrequestsuccessIsVerifiedAsToTestCreateSalesOrder(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getCreateSalesorderresp(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test createSalesOrder")
    public void statuscodeIsVerifiedAsStatusCodeToTestCreateSalesOrder(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getCreateSalesorderresp(),scenario.getName());
    }

    @And("message is verified {string} to test createSalesOrder")
    public void messageIsVerifiedToTestCreateSalesOrder(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getCreateSalesorderresp(),scenario.getName());
    }

    @And("create sales order with payload")
    public void createSalesOrderWithPayload() {
        setQuantity(1);
        setUoM("Manual");
        setBarCode("xyc");
        setBinCode("fgh");
        setDeliveryDate(NameUtils.DateUtils.getCurrentDate());

    }

    @And("Call create sales order api")
    public void callCreateSalesOrderApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setCreateSalesorderresp(NeuconnectFunction.CreateSalesOrder(getUserToken(),getCustomerReferenceId(),getWarehouseCode(),getItemCode(),getQuantity(),getUoM(),getBarCode(),getBinCode(),getDeliveryDate()));
        PrintUtil.PrintSuccessLog(getCreateSalesorderresp());
    }
}