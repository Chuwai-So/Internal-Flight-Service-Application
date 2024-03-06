
### Agent:

- create booking (stops?) (giving trip discounts as extensions)
- search trips
- filter trips (maybe an extensions)
- cancelling
- storing passenger info
- storing customer info

### Sales:

- global discounts
- set price per kilometer

### Admin:

- create account
- modify accounts(delete/change(e.g. give roles))
- search employee

### Accounting:

- view dashboard

### General Use Cases

- log in
	- 
- log out



### Detailed Use Cases
<<<<<<< Updated upstream
## General Use Case 
	
1.Log in
	Name: Log In
	Actor: All user
	Description:  User of the Application logs in 
	Precondition: None
	Scenario: 1. Actor opens the application 
			   2.System asks to verify actor’s user-name and password
			   3.User provides user-name and password
			   4. System verify the given information
               5. If all information checks out, system allows access to the user
	Result: User successfully logged in.
	Extensions: None
	Exceptions: 3.User provides user-name and password
				3.1 System displays related error messages
				3.2 go back to step 2.
				
 2.Log out
	 Name: Log Out
	 Actor: All User
	 Description: User of the Application logs out
<<<<<<< Updated upstream
	 Precondition: User is logged in
    Scenario: 1. System shows the option for actor to leave the application 
            2. Actor confirms to leave the application
            3. System will display message showing the actor has left the application
    Result: User has left the application
    Extensions: None
    Exceptions: None
<<<<<<< Updated upstream


## Search Trip
	
	Name: Search trip
	Actor: Agent
	Description:  The agent searches for a trip and sees various trips to choose.
	Precondition: The agent person is logged in.
	Scenario: 
		1. System shows option to enter the airport for arrival and destination
		2. Agent enters start airport and destination
		3. System shows option to enter arrival date
		4. Agent enters the date for arrival 
		5. System shows trips
		6. System shows option to filter the search
		7. Agent 

	Result:
	Extensions: 
	Exceptions:


	create booking
	Name: create booking
	Actor: Agent
	Description:  Agent creates a booking out of a trip 
	Precondition: Log In
	Scenario:     1. <u>Actor search trips</u>
			   2. Actor selects one trip based on the users preferences 
			   3. System displayes the selected trip and ask for the extra information
			   4. Actor inserts all the extra information that the customer prefers.
			   5. System asks if the Actor wants to add a trip discount
			   6. Actor says no and confirms the booking 
			   7. System saves all this information in the database creating a booking
			    
	Result: A booking was created
	Extensions:     6a Actor confirms that he wants discounts
						1. System asks for how much discount he wants
						2. Actor inserts a percentage
						3. System reduces the final price by the percentage and returns to step 7
							
	Exceptions: none
	
## Use Case
	
	Name: 
	Actor: 
	Description:  
	Precondition: 
	Scenario: 1.

	Result:
	Extensions: 
	Exceptions:
=======
	 Precondition: User 
=======
	 
=======
>>>>>>> Stashed changes
>>>>>>> Stashed changes
