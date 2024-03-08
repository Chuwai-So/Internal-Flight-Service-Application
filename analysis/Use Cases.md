
### Agent:

- [ ] create booking (stops?) (giving trip discounts as extensions)
- [x] search trips
- [x] filter trips (maybe an extensions)
- [ ] cancelling
- [ ] storing passenger info
- [ ] storing customer info

### Sales:

- [ ] set global discounts
- [ ] set price per kilometer

### Admin:

- [ ] create account
- [ ] modify accounts(delete/change(e.g. give roles))
- [ ] search employee

### Accounting:

- [ ] view dashboard

### General Use Cases

- [x] log in
- [x] log out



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
		1. System shows option to enter the airport for arrival and destination and 
		shows a search option
		3. Agent enters start airport and destination //either he simply cannot enter //the same airport twice or it needs to be an extension 
		4. System shows option to enter arrival date
		5. Agent enters the date for arrival 
		6. Agent chooses the search option
		7. System shows trips
	Result: The system shows the trips according the given airport for arrival and 
	destination and the date.
	Extensions: none
	Exceptions: none

##  Filter trip search
	
	Name: Filter trip search
	Actor: Agent
	Description: Agent filter the search of trips by time of travel, 
	Precondition: Agent is logged in
	Scenario: 
	1. <u>search trip</u>
	2. System shows option to filter the search by time of travel and by price
	3. Agent filters by fastest trips
	4. System shows the trips ascending by time of travel
	Result: System shows the trips ascending by the selected parameter
	Extensions: 
	3a. Agent filters by price
	1. System shows the trips ascending by price
	2. Use case ends here
	Exceptions: none


## Create booking
	Name: create booking
	Actor: Agent
	Description:  Agent creates a booking out of a trip 
	Precondition: Log In //referring to a use case or a "situation"? log in or Agent //needs to be logged in
	Scenario:     1. <u>Actor searches trips</u>
			   2. Actor selects one trip based on the users preferences 
			   3. System displays the selected trip and asks for the extra information
			   4. Actor inserts all the extra information that the customer prefers.
			   5. System asks if the Actor wants to add a trip discount
			   6. Actor says no and confirms the booking //maybe add the "storing customer information" and or creating passenger list ...
			   7. System saves all this information in the database creating a booking
			   
			    
	Result: A booking was created
	Extensions:     6a Actor confirms that he wants a discount
						1. System asks for how much discount he wants
						2. Actor inserts a percentage
						3. System reduces the final price by the percentage and returns to step 7
							
	Exceptions: none

## Storing customer information //should this be before or during a booking?!
	
Name: Storing customer information
Actor: Agent
Description:  Storing all necessary information about the customer
Precondition: Agent is logged in
Scenario: 
	1. System shows option to register a new customer
	2. Agent chooses option to register a new customer
	3. System shows fields for entering personal information and shows a confirm option //should this be detailed? entering  first and last name, address, email address and ... is *and* //typically a new step?
	4. Agent enters personal information
	5. Agent clicks confirm
	6. System confirms the new registration of a customer
Result: A new customer is registered in the system.
Extensions: 4a. Agent clicks confirm //are these extensions or exceptions?
			1. System shows error because no information is inserted
			2. Back to step 3
		   5a. System shows an error, because of missing or incorrect information
			1. back to step 3
Exceptions: none
## Use Case
	
Name: 
Actor: 
Description:  
Precondition: 
Scenario: 
	1.
Result:
Extensions: 
Exceptions:

