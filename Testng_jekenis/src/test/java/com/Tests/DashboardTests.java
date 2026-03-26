package com.Tests;

import org.testng.annotations.Test;

import com.Pages.DashboardPage;
import com.Pages.LoginPage;
import com.Utilities.DPExcel;

public class DashboardTests extends BaseTest{

    @Test(
        dataProvider = "excelData",
        dataProviderClass = DPExcel.class,
        description = "Verify Dashboard Page using Data Driven approach"
    )
    public void dashboardTest(String username, String password) {
        LoginPage objLogin = new LoginPage(getDriver());
        objLogin.login(username, password);
        if (username.equalsIgnoreCase("Admin")) {
            DashboardPage objDashboardPage = new DashboardPage(getDriver());
            objDashboardPage.verifyDashboardPageTitle();
            objDashboardPage.verifyQuickLaunchOptions();
        }
        else {
        	System.out.println("Skipping dahboard validation for invalid user:"+username);
        }
        }
    }
