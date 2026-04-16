package ApiAutomation.TestCases.Neuconnect.NeuconnectSteps;

import ApiAutomation.Neuconnect.POM.Auth.Authentication.AuthGenerics;
import ApiAutomation.Neuconnect.POM.Auth.Authentication.Login;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect.NeuconnectFunction;
import ApiAutomation.Neuconnect.Utils.Asserts.AssertUtils;
import ApiAutomation.Neuconnect.Utils.Credentials;
import ApiAutomation.Neuconnect.Utils.PortUtils;
import ApiAutomation.Neuconnect.Utils.PrintUtil;
import ApiAutomation.Neuconnect.Utils.env.envConfig;
import groovy.util.logging.Log;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class ListDepartmentSteps {
    public String getJwtToken() {
        return JwtToken;
    }

    public void setJwtToken(String jwtToken) {
        JwtToken = jwtToken;
    }

    private String JwtToken;

    public String getDepartmentListResponse() {
        return DepartmentListResponse;
    }

    public void setDepartmentListResponse(String departmentListResponse) {
        DepartmentListResponse = departmentListResponse;
    }

    private String DepartmentListResponse;
    private Scenario scenario;

    @Before
    public void beforeScanerio(Scenario scenario){this.scenario= scenario;}
    @Given("A user has logged in access with list Department")
    public void aUserHasLoggedInAccessWithListDepartment() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail, Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());

    }

    @When("List Department api called")
    public void listDepartmentApiCalled() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setDepartmentListResponse(NeuconnectFunction.ListDepartment(getJwtToken()));
        PrintUtil.PrintSuccessLog(getDepartmentListResponse());

    }

    @And("isApiHandled is verified as {string} to test Department")
    public void isapihandledIsVerifiedAsToTestDepartment(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getDepartmentListResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test Department")
    public void isrequestsuccessIsVerifiedAsToTestDepartment(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getDepartmentListResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test list Department")
    public void statuscodeIsVerifiedAsStatusCodeToTestListDepartment(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getDepartmentListResponse(),scenario.getName());
    }

    @And("message is verified {string} to test update list Department")
    public void messageIsVerifiedToTestUpdateListDepartment(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getDepartmentListResponse(),scenario.getName());
    }

    @Given("a user is logged in with invalid token to test list Department")
    public void aUserIsLoggedInWithInvalidTokenToTestListDepartment() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.userEmail,Credentials.userPass)));
        PrintUtil.PrintSuccessLog(getDepartmentListResponse());


    }

    @Given(" a user is logged in with invalid token to test list Department")
    public void aUserIsLoggedInWithoutAccessToListUserApi() {
        setJwtToken("");
    }

    @Given("a user is logged in without access to list Department api")
    public void aUserIsLoggedInWithoutAccessToListDepartmentApi() {
        setJwtToken("");
    }
}
