package com.grid.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class PIMPage extends BasePage {

    @FindBy(xpath = "//h6[text()='PIM']")
    private WebElement pimHeader;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement addButton;

    @FindBy(name = "firstName")
    private WebElement firstNameField;

    @FindBy(name = "middleName")
    private WebElement middleNameField;

    @FindBy(name = "lastName")
    private WebElement lastNameField;

    @FindBy(xpath = "//label[text()='Employee Id']/parent::div/following-sibling::div/input")
    private WebElement employeeIdField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    @FindBy(xpath = "//h6[text()='Add Employee']")
    private WebElement addEmployeeHeader;

    @FindBy(xpath = "//span[contains(@class,'oxd-toast-content-text')]")
    private WebElement successMessage;

    @FindBy(xpath = "(//input[@placeholder='Type for hints...'])[1]")
    private WebElement employeeNameSearchField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@role='row']")
    private List<WebElement> searchResults;

    @FindBy(xpath = "//span[text()='No Records Found']")
    private WebElement noRecordsMessage;

    public PIMPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verify PIM page is displayed")
    public boolean isPIMPageDisplayed() {
        return isDisplayed(pimHeader);
    }

    @Step("Click Add button")
    public PIMPage clickAddButton() {
        click(addButton);
        return this;
    }

    @Step("Enter first name: {firstName}")
    public PIMPage enterFirstName(String firstName) {
        sendKeys(firstNameField, firstName);
        return this;
    }

    @Step("Enter middle name: {middleName}")
    public PIMPage enterMiddleName(String middleName) {
        sendKeys(middleNameField, middleName);
        return this;
    }

    @Step("Enter last name: {lastName}")
    public PIMPage enterLastName(String lastName) {
        sendKeys(lastNameField, lastName);
        return this;
    }

    @Step("Get employee ID")
    public String getEmployeeId() {
        return employeeIdField.getAttribute("value");
    }

    @Step("Click Save button")
    public PIMPage clickSave() {
        click(saveButton);
        return this;
    }

    @Step("Add employee with details - First: {firstName}, Last: {lastName}")
    public PIMPage addEmployee(String firstName, String middleName, String lastName) {
        clickAddButton();
        waitForVisibility(addEmployeeHeader);
        enterFirstName(firstName);
        if (middleName != null && !middleName.isEmpty()) {
            enterMiddleName(middleName);
        }
        enterLastName(lastName);
        String empId = getEmployeeId();
        clickSave();
        return this;
    }

    @Step("Verify success message is displayed")
    public boolean isSuccessMessageDisplayed() {
        return isDisplayed(successMessage);
    }

    @Step("Get success message")
    public String getSuccessMessage() {
        return getText(successMessage);
    }

    @Step("Search employee by name: {employeeName}")
    public PIMPage searchEmployeeByName(String employeeName) {
        sendKeys(employeeNameSearchField, employeeName);
        click(searchButton);
        return this;
    }

    @Step("Get search results count")
    public int getSearchResultsCount() {
        try {
            Thread.sleep(2000); // Wait for search results
            return searchResults.size();
        } catch (InterruptedException e) {
            return 0;
        }
    }

    @Step("Verify no records message is displayed")
    public boolean isNoRecordsMessageDisplayed() {
        return isDisplayed(noRecordsMessage);
    }

    @Step("Verify Add Employee page is displayed")
    public boolean isAddEmployeePageDisplayed() {
        return isDisplayed(addEmployeeHeader);
    }
}
