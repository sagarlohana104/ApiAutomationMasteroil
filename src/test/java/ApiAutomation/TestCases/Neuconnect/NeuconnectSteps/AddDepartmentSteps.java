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
import io.cucumber.java.en.When;

import javax.lang.model.element.Name;

public class AddDepartmentSteps {
    public String getJwtToken() {
        return JwtToken;
    }

    public void setJwtToken(String jwtToken) {
        JwtToken = jwtToken;
    }

    private String JwtToken;

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    private String departmentName;
    private Scenario scenario;

    public String getAddDepartmentResponse() {
        return AddDepartmentResponse;
    }

    public void setAddDepartmentResponse(String addDepartmentResponse) {
        AddDepartmentResponse = addDepartmentResponse;
    }

    public String getListDepartmentResponse() {
        return ListDepartmentResponse;
    }

    public void setListDepartmentResponse(String listDepartmentResponse) {
        ListDepartmentResponse = listDepartmentResponse;
    }

    private String AddDepartmentResponse;
    private String ListDepartmentResponse;


    @Before
    public void Beforedepartment(Scenario scenario){
        this.scenario=scenario;
    }





    @Given("A user has logged in access with add Department")
    public void Auserhasloggedinaccesswithadddepartment(){
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());

    }



    @And("Add dept with valid payload")
    public void addDeptWithValidPayload() {
        setDepartmentName(NameUtils.getUniqueName(""));

        PrintUtil.PrintSuccessLog("payload " + getDepartmentName());
    }



    @And("dept list api called")
    public void deptListApiCalled() {
        //PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListDepartmentResponse(NeuconnectFunction.ListDepartment(getJwtToken()));
        PrintUtil.PrintSuccessLog("Response : " + getListDepartmentResponse());

    }

    @And("isApiHandled is verified as {string} to add Department")
    public void isapihandledIsVerifiedAsToAddDepartment(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddDepartmentResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to add Department")
    public void isrequestsuccessIsVerifiedAsToAddDepartment(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddDepartmentResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test add Department")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddDepartment(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddDepartmentResponse(),scenario.getName());
    }

    @And("message is verified {string} to test add Department")
    public void messageIsVerifiedToTestAddDepartment(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddDepartmentResponse(),scenario.getName());
    }

    @And("Add dept api caled")
    public void addDeptApiCaled() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddDepartmentResponse(NeuconnectFunction.AddDepartment(getJwtToken(),getDepartmentName()));
        PrintUtil.PrintSuccessLog(getAddDepartmentResponse());
    }

    @Given("a user is logged in without access to list add department")
    public void aUserIsLoggedInWithoutAccessToListAddDepartment() {
        String token = AuthGenerics.getJwtToken(
                Login.loginViewer(Credentials.userEmail, Credentials.userPass)
        );
        setJwtToken(token);   //  very important
        PrintUtil.PrintSuccessLog("TOKEN (NO ACCESS): " + token);

    }

    @Given("a user is logged in with invalid token to test add department")
    public void aUserIsLoggedInWithInvalidTokenToTestAddDepartment() {
        setJwtToken(""); // invalid token
        PrintUtil.PrintSuccessLog("INVALID TOKEN USED");


    }
}
