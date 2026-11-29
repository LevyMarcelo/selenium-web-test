package br.com.selenium.tests;

import br.com.selenium.pages.InventoryPage;
import br.com.selenium.pages.LoginPage;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;

public class LoginTest extends BaseTest {

    @Test(description = "CT-001: Realizar login com sucesso")
    public void loginSuccessfullyTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        InventoryPage inventoryPage = new InventoryPage(driver);

        assertThat(inventoryPage.getPageTitle(), is("Products"));
        assertThat(inventoryPage.isInventoryListDisplayed(), is(true));
    }

    @Test(description = "CT-002: Realizar login com senha incorreta")
    public void loginWithIncorrectPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "invalid_password");

        assertThat(loginPage.getErrorMessage(), is("Epic sadface: Username and password do not match any user in this service"));
    }

    @Test(description = "CT-003: Realizar login com usuário inexistente")
    public void loginWithNonexistentUserTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("invalid_user", "secret_sauce");

        assertThat(loginPage.getErrorMessage(), is("Epic sadface: Username and password do not match any user in this service"));
    }

    @Test(description = "CT-004: Realizar login com usuário e senha vazios")

    public void loginWithEmptyUsernameAndPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "");

        assertThat(loginPage.getErrorMessage(), is("Epic sadface: Username is required"));
    }

    @Test(description = "CT-005: Realizar login com usuário vazio")
    public void loginWithEmptyUsernameTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("", "secret_sauce");

        assertThat(loginPage.getErrorMessage(), is("Epic sadface: Username is required"));
    }

    @Test(description = "CT-006: Realizar login com senha vazia")
    public void loginWithEmptyPasswordTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("standard_user", "");

        assertThat(loginPage.getErrorMessage(), is("Epic sadface: Password is required"));
    }

    @Test(description = "CT-007: Realizar login com usuário bloqueado")
    public void loginWithLockedOutUserTest() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("locked_out_user", "secret_sauce");

        assertThat(loginPage.getErrorMessage(), is("Epic sadface: Sorry, this user has been locked out."));
    }
}
