@multi_utilisateur
Feature: Authentification avec multi utilisateur
  Je souhaite me connecter sur l application avec multi utilisateur

  @multi_utilisateur
  Scenario Outline: Je souhaite me connecter sur l application avec multi utilisateur
    Given Je me connecte sur l application
    When Je saisis le username "<email>"
    And Je saisis le password "<password>"
    And Je clique sur le bouton login

    Examples: 
      | email                | password |
      | admin@yourstore.com  | admin    |
      | admin1@yourstore.com | admin1   |
      | admin2@yourstore.com | admin2   |
      | admin3@yourstore.com | admin3   |