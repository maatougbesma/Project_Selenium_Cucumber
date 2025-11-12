@authentification_utils
Feature: Authentification sur l application nopcommerce
  En tant que utilisateur, je souhaite naviguer

  Background: 
    Given Je me connecte sur l application
    When Je saisis le username "admin@yourstore.com" 
    And Je saisis le password "admin"
    And Je clique sur le bouton login

  @login_CasPassant
  Scenario: Authentification sur l application nopcommerce - cas passant
    Then Je me redirige vers la page home "Dashboard"

  @logout
  Scenario: Je souhaite me deconnecter de l application nopcommerce
    When Je clique sur le bouton logout
    Then Je me redirige vers la page "Authentification"