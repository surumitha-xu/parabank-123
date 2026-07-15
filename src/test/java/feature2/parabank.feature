Feature:  verify parabank transaction
Scenario: verifying transaction in parabank successfully
Given  user is on the parabank loginpage
When user login with valid credendial  and send amound to transaction
Then  verifying the amount transfer successfully.

