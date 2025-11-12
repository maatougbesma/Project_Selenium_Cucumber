package com.e2eTest.automation.step_definitions;

import org.junit.Assert;

import com.e2eTest.automation.page_objects.Authentification_Utilspage;
import com.e2eTest.automation.utils.SeleniumUtils;
import com.e2eTest.automation.utils.Validations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Authentification_UtilsStepDefinition {
	
	public Authentification_Utilspage authentification_Utilspage;
	public SeleniumUtils seleniumUtils;
	public Validations validation;
	public Authentification_UtilsStepDefinition() {
		authentification_Utilspage = new Authentification_Utilspage();
		seleniumUtils = new SeleniumUtils();
		validation = new Validations();
	}
	

	@Given("Je me connecte sur l application")
	public void JeMeConnecteSurLApplication() {	
		authentification_Utilspage.goToUrl();
	}

	@When("Je saisis le username {string}")
	public void JeSaisisLeUsername(String email) {
		seleniumUtils.writeText(Authentification_Utilspage.email, email); 
		
	}

	@When("Je saisis le password {string}")
	public void JeSaisisLePassword(String password) {
		seleniumUtils.writeText(Authentification_Utilspage.password, password);
	}

	@When("Je clique sur le bouton login")
	public void JeCliqueSurLeBoutonLogin() {
		seleniumUtils.click(Authentification_Utilspage.btnLogin);
	}

	@Then("Je me redirige vers la page home {string}")
	public void jeMeRedirigeVersLaPageHome(String title) {
		 String title_page = Authentification_Utilspage.titlePage.getText();
		 Assert.assertEquals(title_page, title);
	}
	
	@When("Je clique sur le bouton logout")
	public void jeCliqueSurLeBoutonLogout() {
	   seleniumUtils.click(Authentification_Utilspage.btnLogout);
	}
	
	@Then("Je me redirige vers la page {string}")
	public void JeMeRedirigeVersLaPage(String title) {
		 String title_page_authentification = Authentification_Utilspage.titlePageAuthentification.getText();
		 Assert.assertEquals(title_page_authentification, title);
}
}
