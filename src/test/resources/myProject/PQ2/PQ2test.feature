@PQ2WebTest @WebTesting
Feature: Login Test in PQ2 portal

  Scenario: Test Login Portal steps
    Given the user is Logged in
    And Verify the user is logged in


  Scenario: Submitting a request to the client SILANES
    Given the user is Logged in
    And Verify the user is logged in
    Given I am on the main page of the system
    And I select the "Mailboxes" option
    And I use the search bar to type "SILANES"
    And I select the client "SILANES" from the results
    And I add comments in the corresponding field
    And I click the Agregar button
    When I click the Send button

  Scenario: Quoting a product for SILANES and sending the PDF
    Given the user is Logged in
    And Verify the user is logged in
    And I select the Quote the Quotable module
    And I go to the requisition search bar
    And I open the requisition card for SILANES
    And I select the requisition card
    And I search for the product in the quoting section
    And I select the product
    And I add the product to the cart
    And I go to the cart
    And I submit the quotation
    And I generate the PDF
    And I send mail

  Scenario: Atender cierre
    Given the user is Logged in
    And Verify the user is logged in
    And I click on the Close Handling module
    And I type SILANES in the client search bar
    And I select the client SILANES
    And I search for the card with the corresponding quotation number
    And I search for the strategy to choose
    And I select the Offensive strategy
    And I select the Value-based selling tactic
    And I enter the justification in the corresponding field
    And I click the Accept button
    And I click the Set Strategy button


    Scenario: Junta Diaria
      Given the user is Logged in as "Dperalta"
      And I go to the Daily Meeting module
      And I select the salesperson
      And I click on the search filter options
      And I select the cliente option
      And I type SILANES in the search bar
      And I select the card with the quotation
      And I publish the strategy using the Publish button

    Scenario: Cerrar Oferta
      Given the user is Logged in as "Gscruz"
      And I go to the Close Offer module
      And I enter SILANES in the search bar
      And I select the client's strategy by amount
      And I validate that the correct card is shown and select it

