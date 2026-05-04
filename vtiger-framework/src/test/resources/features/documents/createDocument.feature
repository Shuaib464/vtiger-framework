Feature: Create Document

  Scenario:Create document with mandatory fields
   Given user is logged into CRM
   When user navigates to "documents" module
   And user create a document with mandatory fields
   Then "document" should be created successfully
   
   Scenario:Create document with all fields
   Given user is logged into CRM
   When user navigates to "documents" module
   And user create a document with all fields
   Then "document" should be created successfully
   
   