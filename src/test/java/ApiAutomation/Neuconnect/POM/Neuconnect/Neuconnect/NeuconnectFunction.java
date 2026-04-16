package ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnect;

import ApiAutomation.Neuconnect.BasePage;
import ApiAutomation.Neuconnect.POM.Neuconnect.Neuconnectendpoints;
import ApiAutomation.Neuconnect.Utils.Constants;
import ApiAutomation.Neuconnect.Utils.PortUtils;
import ApiAutomation.Neuconnect.Utils.PrintUtil;
import net.minidev.json.JSONObject;
import org.apache.commons.collections4.Put;
import org.json.JSONArray;

import java.nio.channels.Pipe;

public class NeuconnectFunction extends BasePage {

    public static String ListUsers(String bearerToken) {

        try {
            JSONObject payload = new JSONObject();
            String Response= MakeApiCall(payload.toString(), Neuconnectendpoints.ListUser, bearerToken, Constants.GET, true, "", "");
            PrintUtil.PrintLog("Response" + Response);
            return Response;

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();

        }
    }
    public static String ListDepartment (String bearerToken){
        try {
            JSONObject payload = new JSONObject();

            String response = MakeApiCall(payload.toString(),Neuconnectendpoints.ListDepartment, bearerToken,Constants.GET,false,"","");
            PrintUtil.PrintLog("Response " + response);
            return  response;
        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return  err.toString();
        }
    }

    public static String AddUser(String bearerToken, String userName, String password,
                                 String email, String phone, String departmentId, String role) {
        try {
            JSONObject payload = new JSONObject();
            payload.put("userName", userName);
            payload.put("password", password);
            payload.put("email", email);
            payload.put("phone", phone);
            payload.put("departmentId", departmentId);
            payload.put("role", role);

            PrintUtil.PrintSuccessLog("PAYLOAD: " + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.AddUser, bearerToken, Constants.POST, false, "", "");
        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String AddDepartment(String bearerToken, String departmentName){
        try {
            JSONObject payload = new JSONObject();
            payload.put("departmentName",departmentName);


            PrintUtil.PrintSuccessLog("Payload  : " + payload.toString());
            return  MakeApiCall(payload.toString(), Neuconnectendpoints.AddDepartment, bearerToken,Constants.POST,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }

    public static String AddBusinessPartnerandVendor(String bearerToken, String vendorCode, String vendorName, String type){
        try {
            JSONObject payload = new JSONObject();
            payload.put("vendorCode", vendorCode);
            payload.put("vendorName", vendorName);
            payload.put("type", type);

            PrintUtil.PrintSuccessLog("Payload  : " + payload.toString());
            return  MakeApiCall(payload.toString(), Neuconnectendpoints.AddBusinessPartnerandvendor, bearerToken,Constants.POST,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintSuccessLog(err.toString());
            return err.toString();
        }
    }
    public static String AddBusinessPartnertoUser(String bearerToken,String userId, String vendorCodes)
    {
        try {
            JSONObject payload = new JSONObject();
            payload.put("userId",userId);
            payload.put("vendorCodes",vendorCodes);


            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(),Neuconnectendpoints.AddBusinessPartnertoUser, bearerToken,Constants.POST, false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String ListAllBusinessPartnersByType(String bearerToken, String Type ){
        try {

            return MakeApiCall("",Neuconnectendpoints.ListAllBusinessPartnersByType, bearerToken,Constants.GET, true,"?Type=",Type);


        }
        catch (Exception err){
            PrintUtil.PrintSuccessLog(err.toString());
            return err.toString();
        }
    }

    public static String ListCity(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListCity,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String ListAllProvinces(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListAllProvinces,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String AddProvince(String bearerToken,String provinceName)
    {
        try {
            JSONObject payload = new JSONObject();
            payload.put("provinceName",provinceName);



            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(),Neuconnectendpoints.AddProvince, bearerToken,Constants.POST, false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String AddCity(String bearerToken,String cityName, String provinceId)
    {
        try {
            JSONObject payload = new JSONObject();
            payload.put("cityName",cityName);
            payload.put("provinceId", provinceId);



            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(),Neuconnectendpoints.AddCity, bearerToken,Constants.POST, false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }

    public static String AddCustomer(String bearerToken, String customerCode, String customerName,
                                     String country, String provinceId, String cityId,
                                     String address, String customerType, String distributerNames) {
        try {
            JSONArray distributerArray = new JSONArray();
            distributerArray.put(distributerNames);

            JSONObject payload = new JSONObject();
            payload.put("customerCode", customerCode);
            payload.put("customerName", customerName);
            payload.put("country", country);
            payload.put("provinceId", provinceId);
            payload.put("cityId", cityId);
            payload.put("address", address);
            payload.put("customerType", customerType);
            payload.put("distributerNames", distributerArray); // ✅ Array

            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.AddCustomer, bearerToken, Constants.POST, false, "", "");

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String ListAllCustomer(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListAllCustomer,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }

    public static String AddItem(String bearerToken, String itemCode, String itemName,
                                 String productCategory, int litres, int canQTY,
                                 String cartonSize, String uom, String subUOM, int groupCode) {
        try {
            JSONObject payload = new JSONObject();
            payload.put("itemCode", itemCode);
            payload.put("itemName", itemName);
            payload.put("productCategory", productCategory);
            payload.put("litres", litres);
            payload.put("canQTY", canQTY);
            payload.put("cartonSize", cartonSize);
            payload.put("uom", uom);
            payload.put("subUOM", subUOM);
            payload.put("groupCode", groupCode);

            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.addItemMaster, bearerToken, Constants.POST, false, "", "");

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }

    public static String AddVehicle(String bearerToken, String vehicleNumber, String description,
                                    String vehicleTypeId, String capacity, String contractorId,
                                    String transportMode, String driverId) {
        try {
            JSONArray driverArray = new JSONArray();
            driverArray.put(driverId);

            JSONObject payload = new JSONObject();
            payload.put("vehicleNumber", vehicleNumber);
            payload.put("description",   description);
            payload.put("vehicleTypeId", vehicleTypeId);
            payload.put("capacity",      capacity);
            payload.put("contractorId",  contractorId);
            payload.put("transportMode", transportMode);
            payload.put("driverIds",     driverArray);   // ✅ Array like distributerNames

            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.AddVehicle,
                    bearerToken, Constants.POST, false, "", "");

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }

    public static String ListAllVehicleTypes(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListAllVehicleTypes,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }

    }
    public static String ListAllItem(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListAllItem,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }

    }
    public static String ListAllContractors(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListAllContractors,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }

    }
    public static String ListAllDrivers(String bearerToken){
        try {
            JSONObject payload = new JSONObject();
            return MakeApiCall("",Neuconnectendpoints.ListAllDrivers,bearerToken,Constants.GET,false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String AddDriver(String bearerToken, String firstName, String lastName,
                                   String email, String phone, String address,
                                   String licenseNumber, String transportMode, String contractorId) {
        try {
            JSONObject payload = new JSONObject();
            payload.put("firstName",     firstName);
            payload.put("lastName",      lastName);
            payload.put("email",         email);
            payload.put("phone",         phone);
            payload.put("address",       address);
            payload.put("licenseNumber", licenseNumber);
            payload.put("transportMode", transportMode);
            payload.put("contractorId",  contractorId);

            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.AddDriver,
                    bearerToken, Constants.POST, false, "", "");

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String AddContractor(String bearerToken, String contractorName,
                                       String address, String city, String country) {
        try {
            JSONObject payload = new JSONObject();
            payload.put("contractorerName", contractorName);
            payload.put("address",          address);
            payload.put("city",             city);
            payload.put("country",          country);

            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.AddContractor,
                    bearerToken, Constants.POST, false, "", "");

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }

    public static String ListDraftedSalesOrderItems(String bearerToken,
                                                    String whsCode,
                                                    String customerReferenceId,
                                                    String deliveryDate) {
        try {
            // Build query parameters
            String queryParams = "?whsCode=" + whsCode +
                    "&customerReferenceId=" + customerReferenceId +
                    "&DeliveryDate=" + deliveryDate;

            return MakeApiCall(
                    "",
                    Neuconnectendpoints.ListDraftedSalesOrderItems + queryParams,
                    bearerToken,
                    Constants.GET,
                    true,
                    "",
                    ""
            );

        } catch (Exception err) {
            PrintUtil.PrintSuccessLog(err.toString());
            return err.toString();
        }
    }

    public static String CreateSalesOrder(String bearerToken, String customerReferenceId,
                                          String whsCode, String itemCode, int quantity,
                                          String uoM, String barCode, String binCode,
                                          String deliveryDate) {
        try {
            JSONObject payload = new JSONObject();
            payload.put("customerReferenceId", customerReferenceId);
            payload.put("whsCode",             whsCode);
            payload.put("itemCode",            itemCode);
            payload.put("quantity",            quantity);
            payload.put("uoM",                 uoM);
            payload.put("barCode",             barCode);
            payload.put("binCode",             binCode);
            payload.put("deliveryDate",        deliveryDate);

            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(), Neuconnectendpoints.AddSalesOrder,
                    bearerToken, Constants.POST, false, "", "");

        } catch (Exception err) {
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String ListAllWarehouses(String bearerToken){
        try {
            JSONObject payload = new JSONObject();

            return MakeApiCall("",Neuconnectendpoints.ListAllWarehouses,bearerToken,Constants.GET,false,"","");
        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }
    public static String CompleteDraftedSalesOrder(String bearerToken,String wareHouseCode, String customerReferenceId)
    {
        try {
            JSONObject payload = new JSONObject();
            payload.put("wareHouseCode",wareHouseCode);
            payload.put("customerReferenceId", customerReferenceId);



            PrintUtil.PrintSuccessLog("payload  :" + payload.toString());
            return MakeApiCall(payload.toString(),Neuconnectendpoints.CompleteDraftedSalesOrder, bearerToken,Constants.POST, false,"","");

        }
        catch (Exception err){
            PrintUtil.PrintErrorLog(err.toString());
            return err.toString();
        }
    }




}

