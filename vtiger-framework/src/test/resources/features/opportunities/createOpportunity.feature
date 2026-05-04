Feature: Create Opportunity

  Scenario:Create opportunity with mandatory fields
   Given user is logged into CRM
   When user navigates to "opportunities" module
   And user create a opportunity with mandatory fields
   Then "opportunity" should be created successfully
   
   Scenario:Create opportunity with all fields
   Given user is logged into CRM
   When user navigates to "opportunities" module
   And user create a opportunity with all fields
   Then "opportunity" should be created successfully
   
   