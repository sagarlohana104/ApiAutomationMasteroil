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
import org.apache.poi.hssf.record.pivottable.PageItemRecord;

public class ListDraftedSalesOrderItemsSteps {
    public String getJwtToken() {
        return jwtToken;
    }

    public void setJwtToken(String jwtToken) {
        this.jwtToken = jwtToken;
    }

    private String jwtToken;

    public String getListDraftedSalesOrderResp() {
        return ListDraftedSalesOrderResp;
    }

    public void setListDraftedSalesOrderResp(String listDraftedSalesOrderResp) {
        ListDraftedSalesOrderResp = listDraftedSalesOrderResp;
    }

    private String ListDraftedSalesOrderResp;
    private Scenario scenario;

    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario=scenario;
    }



    @Given("A user has logged in access with ListDraftedSalesOrderItems")
    public void AuserhasloggedinaccesswithListDraftedSalesOrderItems(){
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.userEmail,Credentials.userPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }

    @When("the user calls the ListDraftedSalesOrderItems API with whsCode,customerReferenceId and DeliveryDate")
    public void theUserCallsTheListDraftedSalesOrderItemsAPIWithWhsCodeCustomerReferenceIdAndDeliveryDate() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListDraftedSalesOrderResp(NeuconnectFunction.ListDraftedSalesOrderItems(getJwtToken(),"WH020","MNR6Z0L8TJPZ","2026-04-13T06:03:12.687Z"));
        PrintUtil.PrintSuccessLog(getListDraftedSalesOrderResp());


    }

    @And("isApiHandled is verified as {string} to test ListDraftedSalesOrderItems")
    public void isapihandledIsVerifiedAsToTestListDraftedSalesOrderItems(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getListDraftedSalesOrderResp(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test ListDraftedSalesOrderItems")
    public void isrequestsuccessIsVerifiedAsToTestListDraftedSalesOrderItems(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getListDraftedSalesOrderResp(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test ListDraftedSalesOrderItems")
    public void statuscodeIsVerifiedAsStatusCodeToTestListDraftedSalesOrderItems(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getListDraftedSalesOrderResp(),scenario.getName());
    }

    @And("message is verified {string} to test ListDraftedSalesOrderItems")
    public void messageIsVerifiedToTestListDraftedSalesOrderItems(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getListDraftedSalesOrderResp(),scenario.getName());
    }
}
