package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.Utils.Api.GenericExtractorsValidators;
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
import org.hibernate.event.spi.PreInsertEvent;

public class AddBusinessPartnertousersteps {

    public String getJwtToken() {
        return JwtToken;
    }

    public void setJwtToken(String jwtToken) {
        JwtToken = jwtToken;
    }

    private String JwtToken;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    private String type;
    private Scenario scenario;

    public String getAddbusinesspartnertouserresp() {
        return Addbusinesspartnertouserresp;
    }

    public void setAddbusinesspartnertouserresp(String addbusinesspartnertouserresp) {
        Addbusinesspartnertouserresp = addbusinesspartnertouserresp;
    }

    private String Addbusinesspartnertouserresp;

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getVendorCodes() {
        return vendorCodes;
    }

    public void setVendorCodes(String vendorCodes) {
        this.vendorCodes = vendorCodes;
    }

    private String userId;
    private String vendorCodes;



    @Before
    public void beforeScenario(Scenario scenario){
        this.scenario= scenario;
    }


    @Given("A user has logged in access with addBusinessPartnertouser")
    public void aUserHasLoggedInAccessWithAddBusinessPartnertouser() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());

    }



    @And("isApiHandled is verified as {string} to addBusinessPartnertouser")
    public void isapihandledIsVerifiedAsToAddBusinessPartnertouser(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddbusinesspartnertouserresp(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to addBusinessPartnertouser")
    public void isrequestsuccessIsVerifiedAsToAddBusinessPartnertouser(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddbusinesspartnertouserresp(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test addBusinessPartnertouser")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddBusinessPartnertouser(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddbusinesspartnertouserresp(),scenario.getName());
    }

    @And("message is verified {string} to addBusinessPartnertouser")
    public void messageIsVerifiedToAddBusinessPartnertouser(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddbusinesspartnertouserresp(),scenario.getName());
    }



    @And("Extract user id from user list")
    public void extractUserIdFromUserList() {
        setUserId(GenericExtractorsValidators.getLastDetail(NeuconnectFunction.ListUsers(getJwtToken()),"data.users","userId",""));
        PrintUtil.PrintSuccessLog("Extract user id " + getUserId());
    }



    @And("Call addbusinesspartnertouser api")
    public void callAddbusinesspartnertouserApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddbusinesspartnertouserresp(NeuconnectFunction.AddBusinessPartnerandVendor(getJwtToken(),getUserId(),getVendorCodes(),"customer"));
        PrintUtil.PrintSuccessLog(getAddbusinesspartnertouserresp());
    }

    @When("extract vendor code from the list all business type api")
    public void extractVendorCodeFromTheListAllBusinessTypeApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));

    }
}
