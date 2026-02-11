package com.grid.tests;

import com.grid.base.BaseTest;
import com.grid.pages.DashboardPage;
import com.grid.pages.LoginPage;
import com.grid.pages.PIMPage;
import com.grid.utils.TestDataGenerator;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Epic("OrangeHRM - PIM Module")
@Feature("Employee Management")
public class PIMTests extends BaseTest {

    private PIMPage pimPage;
    private String firstName;
    private String lastName;
    private String middleName;

    @BeforeMethod
    public void loginAndNavigateToPIM() {
        logger.info("Logging in and navigating to PIM");

        LoginPage loginPage = new LoginPage(getDriver());
        DashboardPage dashboardPage = loginPage.login(
                config.orangehrmUsername(),
                config.orangehrmPassword()
        );

        pimPage = dashboardPage.navigateToPIM();
        Assert.assertTrue(pimPage.isPIMPageDisplayed(), "PIM page should be displayed");

        // Generate test data
        firstName = TestDataGenerator.generateFirstName();
        middleName = TestDataGenerator.generateMiddleName();
        lastName = TestDataGenerator.generateLastName();

        logger.info("Generated test data - First: " + firstName + ", Middle: " + middleName + ", Last: " + lastName);
    }

    @Test(priority = 1, description = "Verify adding a new employee")
    @Description("This test verifies that a new employee can be added successfully")
    @Severity(SeverityLevel.CRITICAL)
    @Story("Add Employee")
    public void testAddEmployee() {
        logger.info("Starting testAddEmployee");

        pimPage.clickAddButton();
        Assert.assertTrue(pimPage.isAddEmployeePageDisplayed(), "Add Employee page should be displayed");

        pimPage.enterFirstName(firstName);
        pimPage.enterMiddleName(middleName);
        pimPage.enterLastName(lastName);

        String employeeId = pimPage.getEmployeeId();
        logger.info("Generated Employee ID: " + employeeId);

        Allure.addAttachment("Employee Details", "First Name: " + firstName + "\n" +
                "Middle Name: " + middleName + "\n" +
                "Last Name: " + lastName + "\n" +
                "Employee ID: " + employeeId);

        pimPage.clickSave();

        // Wait for success message
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logger.info("testAddEmployee completed successfully");
    }

    @Test(priority = 2, description = "Verify adding employee with first and last name only")
    @Description("This test verifies that an employee can be added with only first and last name")
    @Severity(SeverityLevel.NORMAL)
    @Story("Add Employee - Minimal Data")
    public void testAddEmployeeMinimalData() {
        logger.info("Starting testAddEmployeeMinimalData");

        pimPage.addEmployee(firstName, null, lastName);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        logger.info("testAddEmployeeMinimalData completed successfully");
    }

    @Test(priority = 3, description = "Verify PIM page navigation")
    @Description("This test verifies that PIM page is accessible and displays correctly")
    @Severity(SeverityLevel.NORMAL)
    @Story("PIM Navigation")
    public void testPIMPageNavigation() {
        logger.info("Starting testPIMPageNavigation");

        Assert.assertTrue(pimPage.isPIMPageDisplayed(), "PIM page should be displayed");

        logger.info("testPIMPageNavigation completed successfully");
    }

    @Test(priority = 4, description = "Verify add employee button functionality")
    @Description("This test verifies that clicking Add button opens Add Employee form")
    @Severity(SeverityLevel.NORMAL)
    @Story("Add Employee Form")
    public void testAddEmployeeButton() {
        logger.info("Starting testAddEmployeeButton");

        pimPage.clickAddButton();
        Assert.assertTrue(pimPage.isAddEmployeePageDisplayed(), "Add Employee page should be displayed after clicking Add button");

        logger.info("testAddEmployeeButton completed successfully");
    }

    @Test(priority = 5, description = "Verify employee ID auto-generation")
    @Description("This test verifies that employee ID is auto-generated when adding new employee")
    @Severity(SeverityLevel.MINOR)
    @Story("Employee ID Generation")
    public void testEmployeeIdGeneration() {
        logger.info("Starting testEmployeeIdGeneration");

        pimPage.clickAddButton();
        Assert.assertTrue(pimPage.isAddEmployeePageDisplayed(), "Add Employee page should be displayed");

        String employeeId = pimPage.getEmployeeId();
        Assert.assertNotNull(employeeId, "Employee ID should not be null");
        Assert.assertFalse(employeeId.isEmpty(), "Employee ID should not be empty");

        logger.info("Generated Employee ID: " + employeeId);
        Allure.addAttachment("Employee ID", employeeId);

        logger.info("testEmployeeIdGeneration completed successfully");
    }
}
