Feature: Create Contact

Scenario: Create contact along with organization
 Given user is logged into CRM
 When  user navigates to {organizations} module
 And user create a organization with mandatory fields
 Then "organization" should be created successfully
 
 When user navigates to {contacts} module
 And user create a contact with mandatory fields 
 Then "contact" should be created successfully