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
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import javax.lang.model.element.Name;

public class AddUserSteps {
    public String getJwtToken() {
        return JwtToken;
    }

    public void setJwtToken(String jwtToken) {
        JwtToken = jwtToken;
    }

    private String JwtToken;

    public String getAddUserResponse() {
        return AddUserResponse;
    }

    public void setAddUserResponse(String addUserResponse) {
        AddUserResponse = addUserResponse;
    }

    private String AddUserResponse;
    private Scenario scenario;
    private String userName;
    private String password;
    private String email;
    private String phone;
    private String departmentId;




    public String getListUserResponse() {
        return ListUserResponse;
    }

    public void setListUserResponse(String listUserResponse) {
        ListUserResponse = listUserResponse;
    }

    private String ListUserResponse;


    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    private String role;

    @Before
    public void beforeScenario(Scenario scenario){this.scenario=scenario;}

    @Given("A user has logged in access with add user")
    public void aUserHasLoggedInAccessWithAddUser() {
        setJwtToken(AuthGenerics.getJwtToken(Login.login(Credentials.SuperAdminEmail,Credentials.SuperAdminPass)));
        PrintUtil.PrintSuccessLog(getJwtToken());
    }
    @And("Extract department id from department list")
    public void extractDepartmentIdFromDepartmentList() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setDepartmentId(GenericExtractorsValidators.getLastDetail(
                NeuconnectFunction.ListDepartment(getJwtToken()),"data.departments","id","0"
        ));
        PrintUtil.PrintSuccessLog("Dept id extract " + getDepartmentId());
        //PrintUtil.PrintSuccessLog(NeuconnectFunction.ListDepartment(getJwtToken()));
    }






    @And("Call add user api")
    public void callAddUserApi() {
        //PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setAddUserResponse(NeuconnectFunction.AddUser(getJwtToken(),getUserName(),getPassword(),getEmail(),getPhone(),getDepartmentId(),getRole()));
        PrintUtil.PrintSuccessLog("Add User response : "+getAddUserResponse());
    }

    @And("Call user list api")
    public void callUserListApi() {
        PortUtils.setPort(envConfig.getEnvInteger("Neuconnect_PORT"));
        setListUserResponse(NeuconnectFunction.ListUsers(getJwtToken()));
        PrintUtil.PrintSuccessLog(getListUserResponse());
    }




    @And("isApiHandled is verified as {string} to test addUser")
    public void isapihandledIsVerifiedAsToTestAddUser(String arg0) {
        AssertUtils.verifiesToReceiveIsApiHandled(arg0,getAddUserResponse(),scenario.getName());
    }

    @And("isRequestSuccess is verified as {string} to test addUser")
    public void isrequestsuccessIsVerifiedAsToTestAddUser(String arg0) {
        AssertUtils.verifiesToReceiveIsRequestSuccess(arg0,getAddUserResponse(),scenario.getName());
    }

    @And("statusCode is verified as {int} to test add user")
    public void statuscodeIsVerifiedAsStatusCodeToTestAddUser(int arg0) {
        AssertUtils.verifiesToReceiveStatusCode(arg0,getAddUserResponse(),scenario.getName());
    }



    @And("Add user with valid payload")
    public void addUserWithValidPayload() {
        setUserName(NameUtils.getUniqueName(""));
        setPassword("Connect!23");
        setEmail(NameUtils.generateUniqueEmail());
        setPhone("+923033399292");
        setRole("fullaccess");
        setDepartmentId(departmentId);
    }

    @And("Add user with duplicate email address")
    public void addUserWithDuplicateEmailAddress() {
        setUserName(NameUtils.getUniqueName(""));
        setPassword("Connect!23");
        setEmail("sagartesting@gmail.com");
        setPhone("+923033399292");
        setRole("fullaccess");
        setDepartmentId(departmentId);
    }

    @And("Add user with duplicate username")
    public void addUserWithDuplicateUsername() {
        setUserName("sagar");
        setPassword("Connect!23");
        setEmail(NameUtils.generateUniqueEmail());
        setPhone("+923033399292");
        setRole("fullaccess");
        setDepartmentId(departmentId);

    }

    @And("Add user with invalid role")
    public void addUserWithInvalidRole() {
        setUserName(NameUtils.getUniqueName(""));
        setPassword("Connect!23");
        setEmail(NameUtils.generateUniqueEmail());
        setPhone("+923033399292");
        setRole("fullaccess12");
        setDepartmentId(departmentId);
    }



    @And("message is verified {string} to test add user")
    public void messageIsVerifiedToTestAddUser(String arg0) {
        AssertUtils.verifiesToReceiveMessage(arg0,getAddUserResponse(),scenario.getName());
    }


}
