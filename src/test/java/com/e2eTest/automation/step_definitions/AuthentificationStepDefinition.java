package com.e2eTest.automation.step_definitions;

import org.junit.Assert;

import com.e2eTest.automation.page_objects.Authentificationpage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuthentificationStepDefinition {
	
	public Authentificationpage authentificationpage;
	public AuthentificationStepDefinition() {
		authentificationpage = new Authentificationpage();
	}
	

	@Given("Je me connecte sur l application")
	public void JeMeConnecteSurLApplication() {	
		authentificationpage.goToUrl();
	}

	@When("Je saisis le username {string}")
	public void JeSaisisLeUsername(String email) {
		authentificationpage.fillEmail(email);
	}

	@When("Je saisis le password {string}")
	public void JeSaisisLePassword(String password) {
		authentificationpage.fillPassword(password);
	}

	@When("Je clique sur le bouton login")
	public void JeCliqueSurLeBoutonLogin() {
		authentificationpage.clickOnBtnLogin();
	}

	@Then("Je me redirige vers la page home {string}")
	public void jeMeRedirigeVersLaPageHome(String title) {
		 String title_page = Authentificationpage.titlePage.getText();
		 Assert.assertEquals(title_page, title);
	}
	
	@When("Je clique sur le bouton logout")
	public void jeCliqueSurLeBoutonLogout() {
		authentificationpage.clickOnBtnLogout();
	}
	
	@Then("Je me redirige vers la page {string}")
	public void JeMeRedirigeVersLaPage(String title) {
		 String title_page_authentification = Authentificationpage.titlePageAuthentification.getText();
		 Assert.assertEquals(title_page_authentification, title);
}
}
