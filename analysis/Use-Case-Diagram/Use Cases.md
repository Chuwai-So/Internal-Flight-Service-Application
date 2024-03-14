##### General Use Cases

| Name:          | Log In                                                                                                                                                                                                                                              |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | All user                                                                                                                                                                                                                                            |
| Description:   | User of the Application logs in                                                                                                                                                                                                                     |
| Pre-condition: | None                                                                                                                                                                                                                                                |
| Scenario:      | 1. Actor opens the application <br>2.System asks to verify actor’s user-name and password<br>3.User provides user-name and password<br>4. System verify the given information<br>5. If all information checks out, system allows access to the user |
| Result:        | User successfully logged in.                                                                                                                                                                                                                        |
| Extensions:    | None                                                                                                                                                                                                                                                |
| Exceptions:    | 3.User provides user-name and password<br>	3.1 System displays related error messages<br>	3.2 go back to step 2.                                                                                                                                    |

| Name:          | Log Out                                                                                                                                                                                   |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | All User                                                                                                                                                                                  |
| Description:   | User of the Application logs out                                                                                                                                                          |
| Pre-condition: | User is logged in                                                                                                                                                                         |
| Scenario:      | 1. System shows the option for actor to leave the application <br>2. Actor confirms to leave the application<br>3. System will display message showing the actor has left the application |
| Result:        | User has left the application                                                                                                                                                             |
| Extensions:    | None                                                                                                                                                                                      |
| Exceptions:    | None                                                                                                                                                                                      |

| Name:          | Search trip                                                                                                                                                                                                                                                                                                    |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                          |
| Description:   | The agent searches for a trip and sees various trips to choose.                                                                                                                                                                                                                                                |
| Pre-condition: | The agent is logged in.                                                                                                                                                                                                                                                                                        |
| Scenario:      | 1. System shows option to enter the airport for arrival and destination and <br>shows a search option<br>3. Agent enters start point and destination  <br>4. System shows option to enter arrival date<br>5. Agent enters the date for arrival <br>6. Agent chooses the search option<br>7. System shows trips |
| Result:        | The system shows the trips according the given airport for arrival and <br>destination and the date.                                                                                                                                                                                                           |
| Extensions:    | None                                                                                                                                                                                                                                                                                                           |
| Exceptions:    | None                                                                                                                                                                                                                                                                                                           |

| Name:          | Filter trip search                                                                                                                                                                                 |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                              |
| Description:   | Agent filter the search of trips by time of travel.                                                                                                                                                |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                |
| Scenario:      | 1. <u>search trip</u><br>2. System shows options to filter the search by time of travel and by price<br>3. Agent filters by fastest trips<br>4. System shows the trips ascending by time of travel |
| Result:        | System shows the trips ascending by the selected parameter.                                                                                                                                        |
| Extensions:    | 3a. Agent filters by price<br>	1. System shows the trips ascending by price<br>	2. Use case ends here                                                                                              |
| Exceptions:    | None                                                                                                                                                                                               |

| Name:          | Create booking                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Description:   | Agent creates a booking out of a trip.                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| Pre-condition: | Actor is logged in.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| Scenario:      | 1. <u>search trips</u><br>2. Actor selects one trip based on the users preferences <br>3. System displays the selected trip and asks for the extra information<br>4. Actor inserts all the extra information that the customer prefers.<br>5. System asks if the Actor wants to add a trip discount <br>6. Actor says no and confirms the booking <br>7. <u>Actor storing customer info</u><br>8. <u>Actor storing passenger info</u><br>9. System saves all this information in the database creating a booking |
| Result:        | A booking was created                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Extensions:    | 6a Actor confirms that he wants a discount<br>	1. System asks for how much discount he wants<br>	2. Actor inserts a percentage<br>	3. System reduces the final price by the percentage and returns to step 7                                                                                                                                                                                                                                                                                                     |
| Exceptions:    | None                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

| Name:          | Storing new customer information                                                                                                                                                                                                                                                                                                |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                           |
| Description:   | Storing all necessary information about the customer                                                                                                                                                                                                                                                                            |
| Pre-condition: | Agent is logged in and in the booking process                                                                                                                                                                                                                                                                                   |
| Scenario:      | 1. System shows option to register a new customer or pick an already existing customer<br>2. Agent chooses option to register a new customer<br>3. System shows fields for entering personal information <br>4. Agent enters personal information<br>5. Agent confirms information<br>6. System stores the customer information |
| Result:        | A new customer is registered in the system.                                                                                                                                                                                                                                                                                     |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                            |
| Exceptions:    | 5a. Agent confirms information<br>	5.1 System shows error, because the customer already exists in the system<br>	5.2 <u>edit customer info</u><br>5b. Agent confirms information<br>	5.1 System shows an error, because of missing or incorrect information<br>	5.2 back to step 3                                              |

| Name:          | Storing passenger information                                                                                                                                                                                                                                                                                                                                     |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                             |
| Description:   | Storing all necessary information about the passengers                                                                                                                                                                                                                                                                                                            |
| Pre-condition: | Agent is logged in and in the booking process                                                                                                                                                                                                                                                                                                                     |
| Scenario:      | 1. System shows option to register a new passenger or pick an already existing passenger<br>2. Agent chooses option to register a new passenger<br>3. System shows fields for entering personal information <br>4. Agent enters personal information<br>5. Agent confirms information<br>6. System stores the passenger information                               |
| Result:        | A new passenger is registered in the system.                                                                                                                                                                                                                                                                                                                      |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                                                              |
| Exceptions:    | 4a. Agent clicks confirm <br>	1. System shows error because no information is inserted<br>	2. Back to step 3<br>5a. System shows an error, because of missing or incorrect information<br>	1. back to step 3<br>5b. Agent confirms information	<br>	5.1 System shows error, because the passenger already exists in the system<br>	5.2 <u>edit passenger info</u> |

| Name:          | Search customer                                                                                                                                                                                                                                                                           |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                     |
| Description:   | Searching for a customer by the name and birthdate.                                                                                                                                                                                                                                       |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                                                                                                       |
| Scenario:      | 1. System shows option to search for customer<br>2. Actor indicates interest to search for a customer<br>3. System shows all customers<br>4. System shows option to filter through the name and birthdate<br>5. Actor enters the name and birthdate<br>6. System displays matching result |
| Result:        |                                                                                                                                                                                                                                                                                           |
| Extensions:    | None                                                                                                                                                                                                                                                                                      |
| Exceptions:    | None                                                                                                                                                                                                                                                                                      |

| Name:          | Edit customer information                                                                                                                                                                                                                                                                                                                                        |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                            |
| Description:   | Changing already existing information about a customer.                                                                                                                                                                                                                                                                                                          |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                                                                                                                                                                              |
| Scenario:      | 1. Actor indicates interest to edit customer information<br>2. <u>search customer</u><br>3. Actor chooses the right result<br>4. System displays all related information<br>5. Actor updates the information he wants to change<br>6. System asks for a confirmation<br>7. Actor confirms changes<br>8. System updates the information for the specific customer |
| Result:        | The customer information is updated.                                                                                                                                                                                                                                                                                                                             |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                                                             |
| Exceptions:    | None                                                                                                                                                                                                                                                                                                                                                             |

| Name:          | Search passenger                                                                                                                                                                                                                                                                                                 |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                            |
| Description:   | Searching for a passenger.                                                                                                                                                                                                                                                                                       |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                                                                                                                              |
| Scenario:      | 1. System shows option to search for passenger<br>2. Actor indicates interest to search for a passenger<br>3. System shows all passengers<br>4. System shows option to filter through the name and birthdate // do we want that?<br>5. Actor enters the name and birthdate<br>6. System displays matching result |
| Result:        |                                                                                                                                                                                                                                                                                                                  |
| Extensions:    | None                                                                                                                                                                                                                                                                                                             |
| Exceptions:    | None                                                                                                                                                                                                                                                                                                             |

| Name:          | Edit passenger information                                                                                                                                                                                                                                                                                                                       |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                            |
| Description:   | Changing already existing information about a passenger.                                                                                                                                                                                                                                                                                         |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                                                                                                                                                              |
| Scenario:      | 1. Actor indicates interest to edit passenger information<br>2. <u>search passenger</u><br>3. System displays all related information for the passenger<br>4. Actor updates the information he wants to change<br>5. System asks for a confirmation<br>6. Actor confirms changes<br>7. System updates the information for the specific passenger |
| Result:        | The passenger information is updated.                                                                                                                                                                                                                                                                                                            |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                                             |
| Exceptions:    | 4a. System displays that no matching results where found<br>	4.1 return to step 3                                                                                                                                                                                                                                                                |

| Name:          | Search booking                                                                                                                                                                                                                                                                |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                         |
| Description:   | Searching for a booking by the booking number.                                                                                                                                                                                                                                |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                                                                                           |
| Scenario:      | 1. System shows option to search for bookings<br>2. Actor indicates interest to search for a booking<br>3. System shows all bookings<br>4. System shows option to filter through the booking number<br>5. Actor enters a booking number<br>6. System displays matching result |
| Result:        |                                                                                                                                                                                                                                                                               |
| Extensions:    | None                                                                                                                                                                                                                                                                          |
| Exceptions:    | None                                                                                                                                                                                                                                                                          |

| Name:          | Cancel Booking                                                                                                                                                                                                                                                                             |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Actor:         | Agent                                                                                                                                                                                                                                                                                      |
| Description:   | Deleting a stored booking.                                                                                                                                                                                                                                                                 |
| Pre-condition: | Agent is logged in.                                                                                                                                                                                                                                                                        |
| Scenario:      | 1. Actor indicates interest to cancel a booking<br>2. <u>search booking</u><br>5. Actor chooses the result<br>6. System displays all the related information<br>7. Actor cancelles the booking<br>8. System asks for a confirmation<br>9. Actor confirms<br>10. System deletes the booking |
| Result:        | The booking has been deleted from the system.                                                                                                                                                                                                                                              |
| Extensions:    | None                                                                                                                                                                                                                                                                                       |
| Exceptions:    | 4a. System displays that no matching results where found.<br>	4.1 return to step 3.                                                                                                                                                                                                        |

| Name:          | Update Booking Information                                                                                                                                                                                                                                      |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                           |
| Description:   | Changing specific informations for a booking.                                                                                                                                                                                                                   |
| Pre-condition: | Agent is logged in and a booking has been created.                                                                                                                                                                                                              |
| Scenario:      | 1. <u>Search for a booking</u><br>2. Actor selects the booking<br>3. System displays all information for this specific booking<br>4. Actor changes the desired information<br>5. System asks for a confirm<br>6. Actor confirms<br>7. System stores the changes |
| Result:        | The booking information have been changed.                                                                                                                                                                                                                      |
| Extensions:    | None                                                                                                                                                                                                                                                            |
| Exceptions:    | None                                                                                                                                                                                                                                                            |

| Name:          | Delete booking information                                                                                                                                                                                                                                                    |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                         |
| Description:   | Deleting information of a specific booking.                                                                                                                                                                                                                                   |
| Pre-condition: | Agent is logged in and a booking has been created.                                                                                                                                                                                                                            |
| Scenario:      | 1. <u>Search for a booking</u><br>2. Actor selects the booking<br>3. System displays an option to delete the information for the booking<br>4. Actor selects the wanted information<br>5. System asks for a confirm<br>6. Actor confirms<br>7. System deletes the information |
| Result:        | The information for the booking has been deleted.                                                                                                                                                                                                                             |
| Extensions:    | None                                                                                                                                                                                                                                                                          |
| Exceptions:    | 6.a Actor denies<br>	1. back to step 3<br>                                                                                                                                                                                                                                    |
##### Sales Manager

| Name:          | Set global discounts                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Sales Manager                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Description:   | Sales Manager sets a global discount on all flights.                                                                                                                                                                                                                                                                                                                                                                                                 |
| Pre-condition: | Sales manager logged in.                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Scenario:      | 1. Actor shows interest in setting a global discount<br>2. System shows two types of discount for the actor to choose, early bird and last minute<br>3. Actor choose early bird discount type<br>4. System asks for time frame to be set to define the early bird<br>5. Actor gives the time frame<br>6. System asks for the discount percentage to be set<br>7. Actor gives the percentage<br>8. System ask for confirmation <br>9. Actor confirms. |
| Result:        | Global Discount being set by the actor.                                                                                                                                                                                                                                                                                                                                                                                                              |
| Extensions:    | 2a. System shows two types of discount for the actor to choose, early bird and last minute<br>	1. Actor choose last minute<br>	2. go to step 4                                                                                                                                                                                                                                                                                                       |
| Exceptions:    | None                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

| Name:          | Set price per KM                                                                                                                                                                                                                                                   |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Actor:         | Sales manager                                                                                                                                                                                                                                                      |
| Description:   | Sales manager set price for every flight per KM.                                                                                                                                                                                                                   |
| Pre-condition: | Sales manager logged in.                                                                                                                                                                                                                                           |
| Scenario:      | 1. Actor shows interest in setting price for each flight per KM<br>2. System asks for the price to be set<br>3. Actor gives the price<br>4. System asks for the timeframe<br>5. Actor gives the timeframe<br>6. Systems asks for confirmation<br>7. Actor confirms |
| Result:        | Price per KM is set by the actor                                                                                                                                                                                                                                   |
| Extensions:    | None                                                                                                                                                                                                                                                               |
| Exceptions:    | None                                                                                                                                                                                                                                                               |

| Name:          | View Dashboard                                                                   |
| -------------- | -------------------------------------------------------------------------------- |
| Actor:         | Accounting manager                                                               |
| Description:   | Accounting manager views the dashboard.                                          |
| Pre-condition: | Accounting manager logged in.                                                    |
| Scenario:      | 1. Actor shows interest in viewing the dashboard<br>2.System shows the Dashboard |
| Result:        | Accounting manager sees the dashboard.                                           |
| Extensions:    | None                                                                             |
| Exceptions:    | None                                                                             |
##### Admin

| Name:          | Create account                                                                                                                                                                                                                                                               |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                                                                                                                                        |
| Description:   | Admin creates a new account with specific user roles.                                                                                                                                                                                                                        |
| Pre-condition: | Admin has to be logged in.                                                                                                                                                                                                                                                   |
| Scenario:      | 1. Admin wants to create a new account<br>2. System asks for all the account information including the user roles // should that be possible?<br>3. Admin fills in the information <br>4. Systems aks for confirm <br>5. Admin confirms<br>6. System stores the account data |
| Result:        | A new account has been created.                                                                                                                                                                                                                                              |
| Extensions:    | None                                                                                                                                                                                                                                                                         |
| Exceptions:    | None                                                                                                                                                                                                                                                                         |

| Name:          | Update accounts                                                                                                                                                                                                                                                                                                                                    |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                                                                                                                                                                                                              |
| Description:   | Admin update information for a already existing account.                                                                                                                                                                                                                                                                                           |
| Pre-condition: | Admin has to be logged in.                                                                                                                                                                                                                                                                                                                         |
| Scenario:      | 1. Actor indicates to want to edit account data<br>2. System displays all the accounts<br>3. <u>search account</u><br>4. Actor chooses the wanted account<br>5. System displays all related information<br>6. Actor edits information he wants to change<br>7. System asks for a confirmation<br>8. Actor confirms<br>9. System stores the changes |
| Result:        | The data for an already existing account has been changed.                                                                                                                                                                                                                                                                                         |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                                               |
| Exceptions:    | None                                                                                                                                                                                                                                                                                                                                               |

| Name:          | Search account                                                                                                                               |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                        |
| Description:   | Admin searches for an account.                                                                                                               |
| Pre-condition: | Admin is logged in.                                                                                                                          |
| Scenario:      | 1. System shows option to search for an account<br>2. Actor enters the name of the employee<br>3. System displays all the matching employees |
| Result:        | System shows all the employees matching a given name.                                                                                        |
| Extensions:    | 2.a Actor enters the employee's ID <br>	1. Back to step 3                                                                                    |
| Exceptions:    | None                                                                                                                                         |

| Name:          | Delete customer                                                                                                                                                                                                               |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                         |
| Description:   | Actor deletes a customer.                                                                                                                                                                                                     |
| Pre-condition: | Actor is logged in.                                                                                                                                                                                                           |
| Scenario:      | 1. System shows option to delete customer<br>2. Actor chooses option to delete customer<br>3. <u>Search customer</u><br>4. Actor chooses the wanted customer<br>5. System asks to confirm for a deletion<br>6. Actor confirms |
| Result:        | The chosen customer is deleted.                                                                                                                                                                                               |
| Extensions:    | None                                                                                                                                                                                                                          |
| Exceptions:    | None                                                                                                                                                                                                                          |

| Name:          | Delete passenger                                                                                                                                                                                                                  |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                             |
| Description:   | Actor deletes a passenger.                                                                                                                                                                                                        |
| Pre-condition: | Actor is logged in.                                                                                                                                                                                                               |
| Scenario:      | 1. System shows option to delete passenger<br>2. Actor chooses option to delete passenger<br>3. <u>Search passenger</u><br>4. Actor chooses the wanted passenger<br>5. System asks to confirm for a deletion<br>6. Actor confirms |
| Result:        | The agent cannot see the passenger anymore. The passenger information are stored in a bin folder?                                                                                                                                 |
| Extensions:    | None                                                                                                                                                                                                                              |
| Exceptions:    | None                                                                                                                                                                                                                              |

| Name:          | Delete account                                                                                                                                                                                          |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                                                                   |
| Description:   | Admin delete selected account.                                                                                                                                                                          |
| Pre-condition: | Admin is logged in.                                                                                                                                                                                     |
| Scenario:      | 1. <u>Search account</u><br>2. Actor selects the desired account<br>3. System shows desired account’s details<br>4. Actor choose to delete the account<br>5. System delete the account from the storage |
| Result:        | Admin successfully deletes the selected account.                                                                                                                                                        |
| Extensions:    | None                                                                                                                                                                                                    |
| Exceptions:    | None                                                                                                                                                                                                    |

------------------------------------------------
### Agent:
- [x] create booking (stops?) (giving trip discounts as extensions)
- [x] search trips
- [x] filter trips (maybe an extensions)
- [x] cancel booking
- [x] storing new passenger info
- [x] storing new customer info
- [x] edit customer info
- [x] edit passenger info
- [x] update booking info
- [x] search booking
- [x] search passenger
- [x] search customer
- [x] (delete passenger)
- [x] (delete customer)

### Sales:
- [x] set global discounts
- [x] set price per kilometer

### Admin:
- [x] create account
- [x] update account
- [x] search account
- [x] delete account

### Accounting:
- [x] view dashboard
- [ ] filter dashboard info

### General Use Cases
- [x] log in
- [x] log out


<<<<<<< Updated upstream
	Precondition: None
=======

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
	z
	Name: Search trip
	Actor: Agent
	Description:  The agent searches for a trip and sees various trips to choose.
	Precondition: The agent is logged in.
	Scenario: 
		1. System shows option to enter the airport for arrival and destination and 
		shows a search option
		3. Agent enters start point and destination  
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
2. System shows options to filter the search by time of travel and by price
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
	Precondition: Actor is logged in
<<<<<<< Updated upstream
	Scenario:     1. <u>search trips</u>
			   2. Actor selects one trip based on the users preferences 
			   3. System displays the selected trip
			   4. 3. System asks for the extra information
			   5. Actor inserts all the extra information that the customer prefers.
			   6. System asks if the Actor wants to add a trip discount 
			   7. Actor says no and confirms the booking 
			   8. <u>Actor storing customer info</u>
			   9. <u>Actor storing passenger info</u>
			   10. System saves all this information in the System creating a booking
=======
	Scenario:     1. <u>searche trips</u>
			   2. Actor selects one trip
			   3. System asks for the classes that is prefered
			   4. Actor chooses the prefered class
			   5. System displays the selected trip and asks for the extra information
			   6. Actor choose not to insert any extra information.
			   7. System asks if the Actor wants to add a trip discount 
			   8. Actor says no and confirms the booking 
			   9. <u>Actor storing customer info</u>
			   10. <u>Actor storing passenger info</u>
			   11. System saves all this information in the database creating a booking
>>>>>>> Stashed changes
			   
			    
	Result: A booking was created
	Extensions:      6a. Actor choose to add extra information
						 1. System asks for the luggae room that is prefered
						 2. Actor choose the prefered luggae room
						 3. System asks for the legroom that is prefereed
						 4. Actor chooeses the prefered legroom
						 5. System asks for the prefered meal
						  6.Actor gives the information about the meal
					8a Actor confirms that he wants a discount
						1. System asks for how much discount he wants
						2. Actor inserts a percentage
						3. System reduces the final price by the percentage and returns to step 7
							
	Exceptions: none

## Storing new customer information 
	
Name: Storing new customer information
Actor: Agent
Description:  Storing all necessary information about the customer
Precondition: Agent is logged in and in the booking process
Scenario: 
	1. System shows option to register a new customer or pick an already existing customer
	2. Agent chooses option to register a new customer
	3. System shows fields for entering personal information 
	4. Agent enters personal information
	5. Agent confirms information
	6. System stores the customer information
Result: A new customer is registered in the system.
Extensions:
		   
Exceptions: 
			5a. Agent confirms information
				5.1 System shows error, because the customer already exists in the system
				5.2 <u>edit customer info</u>
			5b.   Agent confirms information
				5.1System shows an error, because of missing or incorrect information
				5.2 back to step 3



### Storing new passenger information 
	
Name: Storing passenger information
Actor: Agent
Description:  Storing all necessary information about the passengers
Precondition: Agent is logged in and in the booking process
Scenario: 
	1. System shows option to register a new passenger or pick an already existing passenger
	2. Agent chooses option to register a new passenger
	3. System shows fields for entering personal information 
	4. Agent enters personal information
	5. Agent confirms information
	6. System stores the passenger information
Result: A new passenger is registered in the system.
Extensions: none
Exceptions: 4a. Agent clicks confirm 
			1. System shows error because no information is inserted
			2. Back to step 3
		   5a. System shows an error, because of missing or incorrect information
			1. back to step 3
		   5b. Agent confirms information
			 5.1 System shows error, because the passenger already exists in the system
			 5.2 <u>edit passenger info</u>

### Search customer
 Name: Search customer
 Actor: Agent 
 Description: Searching for a customer by the name and birthdate
 Precondition: Agent is logged in
 Scenario:
    1. System shows option to search for customer
    2. Actor indicates interest to search for a customer
    3. System shows all customers
    4. System shows option to filter through the name and birthdate
    5. Actor enters the name and birthdate
    6. System displays matching result
Extension: 
Exception:
## edit customer information
	
Name: edit customer information
Actor: Agent
Description:  changing already existing information about a customer
Precondition: Agent is logged in
Scenario: 
	1. Actor indicates interest to edit customer information
	2. <u>search customer</u>
	3. Actor chooses the right result
	4. System displays all related information
	5. Actor updates the information he wants to change
	6. System asks for a confirmation
	7. Actor confirms changes
	8. System updates the information for the specific customer
	
Result: The customer information is updated
Extensions: none
		   
Exceptions:

### Search passenger
 Name: Search passenger
 Actor: Agent 
 Description: Searching for a passenger
 Precondition: Agent is logged in
 Scenario:
    1. System shows option to search for passenger
    2. Actor indicates interest to search for a passenger
    3. System shows all passengers
    4. System shows option to filter through the name and birthdate // do we want that?
    5. Actor enters the name and birthdate
    6. System displays matching result
Extension: 
Exception:

## edit passenger information
	
Name: edit passenger information
Actor: Agent
Description:  changing already existing information about a passenger
Precondition: Agent is logged in
Scenario: 
	1. Actor indicates interest to edit passenger information
	2. <u>search passenger</u>
	3. System displays all related information for the passenger
	4. Actor updates the information he wants to change
	5. System asks for a confirmation
	6. Actor confirms changes
	7. System updates the information for the specific passenger
	
Result: The passenger information is updated
Extensions: none
		   
Exceptions: 4a. System displays that no matching results where found
				4.1 return to step 3

### Search booking
 Name: Search booking
 Actor: Agent 
 Description: Searching for a booking by the booking number
 Precondition: Agent is logged in
 Scenario:
    1. System shows option to search for bookings
    2. Actor indicates interest to search for a booking
    3. System shows all bookings
    4. System shows option to search through a booking number
    5. Actor enters a booking number
    6. System displays matching result
Extension: 
Exception:
 
### cancel Booking
	
Name: cancel Booking
Actor: Agent
Description: deleting a stored booking
Precondition: Agent is logged in
Scenario: 
	1. Actor indicates interest to cancel a booking
	2. <u>search booking</u>
	5. Actor chooses the result
	6. System displays all the related information
	7. Actor cancelles the booking
	8. System asks for a confirmation
	9. Actor confirms
	10. System deletes the booking 
	
Result: The booking has been deleted from the system
Extensions: none
		   
Exceptions: 4a. System displays that no matching results where found
				4.1 return to step 3
Exceptions: none


### Update Booking Information
	
Name: Update Booking Information
Actor: Agent
Description: changing specific informations for a booking
Precondition: Agent is logged in and a booking has been created
Scenario: 
	1. <u>Search for a booking</u>
	2. Actor selects the booking
	3. System displays all information for this specific booking
	4. Actor changes the desired information
	5. System asks for a confirm
	6. Actor confirms
	7. System stores the changes
	
	
Result: The booking informations have been changed
Extensions: none
		   
Exceptions:

### Delete booking information
	
Name: Delete booking information
Actor: Agent
Description: deleting information of a specific booking
Precondition: Agent is logged in and a booking has been created
Scenario: 
	1. <u>Search for a booking</u>
	2. Actor selects the booking
	3. System displays an option to delete the booking
	4. System asks for a confirm
	5. Actor confirms
	6. System deletes the booking
	
	
Result: The information for the booking has been deleted.
Extensions: none  
Exceptions: 6.a Actor denies
     1. back to step 3


### Sales Manager
 
1.Name: Sales manager set global discounts
 Actor: Sales Manager
  Description: Sales Manager sets a global discount on all flights
  Precondition: Sales manager logged in
  Scenario: 1. Actor shows interest in setting a global discount
    2. System shows two types of discount for the actor to choose, early bird and last minute
    3. Actor choose early bird discount type
    4. System asks for timeframe to be set to define the early bird
    5. Actor gives the timeframe
    6. System asks for the discount percentage to be set
    7. Actor gives the percentage
    8. System ask for confirmation 
    9. Actor confirms.
  Result: Global Discount being set by the actor
  Extension: 2a System shows two types of discount for the actor to choose, early bird and last minute
2a.1 Actor choose last minute
2a.2 go to step 4
Exceptions: None

2.Name: Sales manager set price per KM
  Actor: Sales manager
  Description: Sales manager set price for every flight per KM
  Precondition: Sales manager logged in
Scenario: 1. Actor shows interest in setting price for each flight per KM
          2. System asks for the price to be set
          3. Actor gives the price
          4. System asks for the timeframe
          5. Actor gives the timeframe
          6. Systems asks for confirmation
          7. Actor confirms
Result: Price per KM is set by the actor
Exception: none
Extension: none

### View Dashboard

Name: View Dashboard
Actor: Accounting manager
Description: Accounting manager views the dashboard
Precondition: Accounting manager logged in
Scenario: 1. Actor shows interest in viewing the dashboard
		2.System shows the Dashboard
Result: Accounting manager sees the dashboard
Exception: none
Extension: none

### Filter Dashboard

Name: Filter Dashboard
Actor: Accounting manager
Description: Accounting manager filters the dashboard by time
Precondition: logged in
Scenario:
   1. <u>view dashboard</u>
   2. System shows option to filter by a timeframe
   3. Actor chooses timeframe
   4. System shows information within the timeframe
Result: Actor can see the dashboard with the information within a certain timeframe
Exceptions:
Extensions:

### Admin
 
1.Name: create account
 Actor: Admin
  Description: Admin creates a new account with specific user roles
  Precondition: Admin has to be logged in 
  Scenario: 
    1. Admin wants to create a new account
    2. System asks for all the account information including the user roles // should that be possible?
    3. Admin fills in the information 
    4. Systems aks for confirm 
    5. Admin confirms
    6. System stores the account data

  Result: A new account has been created
  
  Extension:  None
  Exceptions: None


1.Name: Update accounts
 Actor: Admin
  Description: Admin update information for a already existing account
  Precondition: Admin has to be logged in 
  Scenario: 
    1. Actor wants to edit account data
    2. System displays all the accounts
    3. <u>search account</u>
    4. Actor chooses the wanted account
    5. System displays all related information
    6. Actor edits information he wants to change
    7. System asks for a confirmation
    8. Actor confirms
    9. System stores the changes
    
  Result: The data for an already existing account has been changed
  
  Extension:  None
  Exceptions: None

### Search account
Name: Search account
Actor: Admin
Description: Admin searches for an account
Precondition: Admin is logged in 
Scenario: 
    1. System shows option to search for an account
    2. Actor enters the name of the employee
    3. System displays all the matching employees
  Result: System shows all the employees matching a given name.
  Extension: 2.a Actor enters the employee's ID 
		  1. Back to step 3
  Exceptions: None

### Delete customer
Name: Delete customer
Actor: Agent
Description: Actor deletes a customer
Precondition: Actor is logged in
Scenario:
    1. System shows option to delete customer
    2. Actor chooses option to delete customer
    3. <u>search customer</u>
    4. Actor chooses the wanted customer
    5. System asks to confirm for a deletion
    6. Actor confirms
Result: The chosen customer is deleted.
Extension:
Exception:

### Delete passenger
Name: Delete passenger
Actor: Agent
Description: Actor deletes a passenger
Precondition: Actor is logged in
Scenario:
    1. System shows option to delete passenger
    2. Actor chooses option to delete passenger
    3. <u>search passenger</u>
    4. Actor chooses the wanted passenger
    5. System asks to confirm for a deletion
    6. Actor confirms
Result: The agent cannot see the passenger anymore. The passenger information are stored in a bin folder?
Extension:
Exception:

### Delete Account
Name: delete account
Actor: Admin
Description: Admin delete selected account
Precondition: Admin is logged in
Scenario: 1.Search account(include)
		2.Actor selects the desired account
		3.System shows desired account’s details
		4.Actor choose to delete the account
		5. System delete the account from the storage
Result: Admin successfully deletes the selected account
Exception: None
Extension: None




>>>>>>> Stashed changes
