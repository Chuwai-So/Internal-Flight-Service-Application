
### General

| Name:       | Log In as Agent                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. Actor opens the application <br>2. System asks to verify actor’s employee ID and password<br>3. User provides employee ID ("1") and password("emp1")<br>4. System verify the given information<br>5. If all information checks out, system allows access to the user                                                                                                                                                |
| Result:     | User successfully logged in.                                                                                                                                                                                                                                                                                                                                                                                           |
| Exceptions: | 3. User provides employee ID ("1") and password("")<br>	3.1. System displays missing password error message<br>	3.2. Go back to step 2<br>3. User provides employee ID ("") and password("emp1")<br>	3.1. System displays missing employee ID error message<br>	3.2. Go back to step 2<br>4. System verify the given information<br>	4.1. System displays invalid credentials error message<br>	4.2. Go back to step 3 |

| Name:           | Log Out                                                                                                                                                                                                                       |
| --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Pre-conditions: | User is logged in                                                                                                                                                                                                             |
| Scenario:       | 1. System shows the option for actor to leave the application <br>2. Actor confirms to leave the application<br>3. System delete authentication credentials and closes connections<br>4. System shows the authentication page |
| Result:         | User has left the application.                                                                                                                                                                                                |
| Exceptions:     | 3. System delete authentication credentials and closes connections<br>	3.1. System displays error during logout error message<br>	3.2. Go back to step 1                                                                      |

———————————————————————————————————
### Admin


| Name:          | Create account                                                                                                                                                                                                                                                                                                                           |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                                                                                                                                                                                                    |
| Pre-condition: | Admin is logged in                                                                                                                                                                                                                                                                                                                       |
| Scenario:      | 1. Admin wants to create a new account<br>2. System asks for all the account information including the user roles <br>3. Admin provides information (first name: **John**, last name: **Doe**, password: **passw0rd**, roles: **Agent**) <br>4. Systems asks for confirmation <br>5. Admin confirms<br>6. System stores the account data |
| Result:        | The account for **John Doe** is created.                                                                                                                                                                                                                                                                                                 |
| Exceptions:    | 6. System stores the account data<br>	6.1. System displays error during creation error message<br>	6.2. Go back to step 2                                                                                                                                                                                                                |


| Name:          | Update accounts                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                                                                                                                                                                                                                                                                            |
| Pre-condition: | Admin is logged in                                                                                                                                                                                                                                                                                                                                                                                               |
| Scenario:      | 1. Actor indicates to want to edit account data<br>2. System displays all the accounts<br>3. Actor chooses **John Doe**<br>4. System asks for account information that should change <br>5. Admin provides information (first name: **Jane**, last name: **Smith**, password: **passw0rd2**, roles: **Service**) <br>6. Systems asks for confirmation <br>7. Admin confirms<br>8. System stores the account data |
| Result:        | The data for the account of **John Doe**, now **Jane Smith** has been changed                                                                                                                                                                                                                                                                                                                                    |
| Exceptions:    | 8. System stores the account data<br>	8.1. System displays error during update error message<br>	8.2. Go back to step 4                                                                                                                                                                                                                                                                                          |
| Extensions:    | 3a. Actor <u>searches</u> for employee based on given criteria and selects **John Doe**<br>	1. Back to step 4                                                                                                                                                                                                                                                                                                    |

| Name:          | Search account                                                                                                                                                |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                         |
| Description:   | Admin searches for an account.                                                                                                                                |
| Pre-condition: | Admin is logged in                                                                                                                                            |
| Scenario:      | 1. System shows option to search for an account<br>2. Actor enters the employee's ID of **1**<br>3. System displays all the matching employees (**John Doe**) |
| Result:        | System shows all the employees matching **John Doe**.                                                                                                         |
| Extensions:    | 2.a Actor enters the last name **Doe**<br>	1. Back to step 3<br>2.a Actor enters the first name **John**<br>	1. Back to step 3                                |

| Name:          | Delete account                                                                                                                                                                                                          |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Admin                                                                                                                                                                                                                   |
| Pre-condition: | Admin is logged in                                                                                                                                                                                                      |
| Scenario:      | 1. Actor indicates to want to edit account data<br>2. System displays all the accounts<br>3. Actor chooses **John Doe**<br>4. Systems asks for confirmation <br>5. Admin confirms<br>6. System deletes the account data |
| Result:        | Admin successfully deletes **John Doe**'s account.                                                                                                                                                                      |
| Exceptions:    | 6. System delete the account data<br>	6.1. System displays error during deletion error message<br>	6.2. Go back to step 4                                                                                               |
| Extensions:    | 3a. Actor <u>searches</u> for employee based on given criteria and selects **John Doe**<br>	1. Back to step 4                                                                                                           |




———————————————————————————————————
### Sales Manager

| Name:          | Set global discounts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Sales Manager                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| Pre-condition: | Sales manager logged in.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| Scenario:      | 1. Actor shows interest in setting a global discount<br>2. System asks for the discount percentage<br>3. Actor gives 22%<br>4. System asks for the timeframe start<br>5. Actor gives the 22.07.2024<br>6. System asks for the timeframe end<br>7. Actor gives the 30.07.2024<br>8. System asks for confirmation<br>9. Actor gives confirmation                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Result:        | Global discount being set by the actor for the 22.07.2024 to 30.07.2024 by **22%**.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Exceptions:    | 3.a Actor gives ***"150"%***<br>    3.1.System let's the Actor know that the percentage is over 100<br>    3.2 return to step 2<br>3.b Actor gives ***"-30"%***<br>    3.1 System let's the Actor know that the percentage is under 0<br>    3.2 return to step 2<br>3.c Actor gives ***"twentytwo"***<br>    3.1 System let's the Actor know that he did not give the right number format<br>    3.2 return to step 2<br>5.a Actor gives ***"tomorrow"***<br>    5.1 System let's the Actor know that he did not insert a valid date<br>    5.2 return to step 4<br>7.a Actor gives ***"in a week"***<br>    7.1 System let's the Actor know that he did not insert a valid date<br>    7.2 return to step 6<br>7.b Actor gives ***"21.07.2024"***<br>    7.1 System let's the Actor know that the end time he set is before the start time.<br>    7.2 return to step 6 |

| Name:          | Set timed discounts                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Sales Manager                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| Pre-condition: | Sales manager logged in.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| Scenario:      | 1. Actor shows interest in setting the timed discounts<br>2. System asks for the minutes before flight departure<br>3. Actor gives 2000 minutes for early bird and 60 for last minute<br>4. System asks for the discount percentages to be set<br>5. Actor gives 10% for early bird and 20% for last minute<br>6. System ask for confirmation <br>7. Actor confirms.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Result:        | timed discounts have been set by the Actor.<br>***Early Bird:*** 2000 min and 10%<br>***Last Minute:*** 60 min and 20%                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| Extensions:    | None                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Exceptions:    | 3.a Actor gives ***"2000"*** minutes for early bird and ***"sixty"*** for last minute<br>    3.1 System let's the Actor know that he did not give the right number format<br>    3.2 return to step 2<br>3.b Actor gives ***"-23"*** minutes for early bird and ***"10"*** for last minute<br>    3.1 System let's the Actor know negative numbers are not allowed<br>    3.2 return to step 2<br>5.a Actor gives ***"fourty"*** for early bird and ***"twenty"*** for last minute<br>    5.1 System let's the Actor know that he did not give the right number format<br>    5.2 return to step 4<br>5.b Actor gives ***"120"%*** for early bird and ***"23"%*** for last minute<br>    5.1 System let's the Actor know that the percentage is over 100<br>    5.2 return to step 4<br>5.c Actor gives ***"-23"%*** for early bird and ***"23"%*** for last minute<br>    5.1 System lets the Actor know that negative percentages are not allowed<br>    5.2 return to step 4 |

| Name:          | Set price per KM                                                                                                                                                                                                                                                                      |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Sales manager                                                                                                                                                                                                                                                                         |
| Pre-condition: | Sales manager logged in.                                                                                                                                                                                                                                                              |
| Scenario:      | 1. Actor shows interest in setting price for each flight per KM<br>2. System asks for the price to be set<br>3. Actor enters **0.80€**<br>4. System asks for the timeframe<br>5. Actor gives the timeframe **January-March**<br>6. Systems asks for confirmation<br>7. Actor confirms |
| Result:        | Price per KM is set by the actor at **0.80€** for the **January** to **March**                                                                                                                                                                                                        |

———————————————————————————————————
### Accounting

#### View Dashboard

Name: View Dashboard
Precondition: Actor logged in
Scenario: 1. Actor shows interest in viewing the dashboard
		2. System shows the Dashboard (**10 bookings have been made, Revenue/Profit generated: 11.000€**)
Result: Accounting manager sees the dashboard

#### Filter Dashboard

Name: Filter Dashboard
Precondition: Actor logged in
Scenario: 1. <u>view dashboard</u>
        2. System shows option to filter by timeframe
        3. Actor enters the timeframe **01.05.2024-31.05.2024**
        4. System shows the information for the entered timeframe (**May 2024**), 
            for each day in a line graph: count of bookings and revenue (**05.05.2024: 4 bookings / 2200€ revenue**)
         
Result:     Accounting manager sees the filtered data

Exception: 3. Actor enters wrong or empty filter(**yesterday - next week**)
          3.1 System displays error message that filter is incorrect

Extension: 4a. System shows information about the chosen extras for all bookings                     found in the timeframe (**2x Luggage/ 4x Vegan Food / 0x Vegetarian                       Food / 10x Legspace, 3x Food: Meat and Fish)



———————————————————————————————————
### Agent

| Name:          | Create Booking                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Pre-condition: | Agent creates a booking out of a trip.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Scenario:      | 1. <u>Search trips</u><br>2. Actor selects one trip from Berlin to Amsterdam, 20-06-2024, with 0 stops <br>3. System directs actor to passenger/customer registration<br>4. <u>Search passenger</u><br>5. Add John Doe as passenger to booking<br>6. Actor chooses the "Vegan Food" extra for the passenger<br>7. <u>Search customer</u><br>8. Select John Doe as customer for the booking<br>9. System asks if the Actor wants to add a trip discount<br>10. Actor confirms the booking without a discount<br>11. System saves all this information in the System creating a booking |
| Result:        | A booking was created                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| Extensions:    | 10. Actor chooses a 10% discount for the booking<br>    10.1. System reduces the final price by 10%<br>    10.2 Go back to step 11                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Exceptions:    | 5. Actor selects no passenger for the booking<br>    5.1 System alerts that the booking needs at least one passenger<br>    5.2 Go back to step 4<br>5. Actor selects John Doe as passenger twice<br>    5.1 System alerts that John Doe was already added<br>    5.2 Go back to step 4                                                                                                                                                                                                                                                                                               |

#### Search customer
 Name: Search customer
 Precondition: Agent is logged in
 Scenario:
    1. System shows option to search for customer
    2. Actor indicates interest to search for a customer
    3. System shows all customers
    4. System shows option to filter through the name and birthdate
    5. Actor enters the name and birthdate (Gottfried, Schmidt, 26.3.1965)
    6. System displays matching result


#### edit customer information
	
Name: edit customer information
Precondition: Agent is logged in
Scenario: 
	1. Actor indicates interest to edit customer information (for Peter Doe)
	2. <u>search customer</u>
	3. Actor chooses the right result (Peter Doe)
	4. System displays all related information (Peter, Doe, 23.04.2000, Tegelsweg 5, Venlo)
	5. Actor updates the information he wants to change (Tegelsweg 5 -> Tegelsweg 10)
	6. System asks for a confirmation
	7. Actor confirms changes
	8. System updates the information for the specific customer
	
Result: The customer information is updated


#### edit passenger information
	
Name: edit passenger information
Precondition: Agent is logged in
Scenario: 
	1. Actor indicates interest to edit passenger information (for Wilhelm Richter)
	2. <u>search passenger</u>
	3. System displays all related information for the passenger (Wilhelm Richter, 22.05.1977, Tegelsweg 19, Venlo)
	4. Actor updates the information he wants to change (Tegelsweg 19, Venlo  -->  AStreet 17, Eindhoven)
	5. System asks for a confirmation
	6. Actor confirms changes
	7. System updates the information for the specific passenger
	
Result: The passenger information is updated
		   
Exceptions: 4a. System displays that no matching results where found
				4.1 return to step 3

#### Search passenger
 Name: Search passenger
 Precondition: Agent is logged in
 Scenario:
    1. System shows option to search for passenger 
    2. Actor indicates interest to search for a passenger
    3. System shows all passengers
    4. System shows option to filter through the name and birthdate 
    5. Actor enters the name and birthdate (Hans Doe, 20.09.1988)
    6. System displays matching result (Displays all all the passengers that are called: Hans Doe and were born at 20.09.1988)

| Name:          | Cancel Booking                                                                                                                                                                                                                                                                           |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                    |
| Pre-condition: | Agent is logged in                                                                                                                                                                                                                                                                       |
| Scenario:      | 1. Actor indicates interest to cancel a booking<br>2. <u>search booking</u><br>3. Actor chooses one booking of the result<br>4. System shows option to cancel the booking<br>5. Actor cancels the booking<br>6. System deletes the booking<br>7. System confirms successful cancellation |
| Result:        | The booking has been deleted from the system                                                                                                                                                                                                                                             |

| Name:          | Cancel Booking Unsuccessful                                                                                                                                                                                                                                                                        |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                              |
| Pre-condition: | Agent is logged in                                                                                                                                                                                                                                                                                 |
| Scenario:      | 1. Actor indicates interest to cancel a booking<br>2. <u>search booking</u><br>3. Actor chooses one booking of the result <br>4. System shows option to cancel the booking<br>5. Actor cancels the booking<br>6. System cannot delete the booking<br>7. System informs about unsuccessful deletion |
| Result:        | The system informs the actor about unsuccessful deletion of the booking                                                                                                                                                                                                                            |
  
| Name:          | Search Booking                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Pre-condition: | Agent is logged in                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Scenario:      | 1. System shows all bookings with their booking number (1, 2) and all editable attributes (employee Id 1,2; customer first name John, Jane; customer last name Doe, Doe; discount 0.0%, 12.5%; price 520€, 630€)<br>2. System shows option to search for bookings<br>3. System shows option to filter through the booking number or customer name<br>4. Actor enters a booking number (1)<br>5. System displays matching result with its booking number and all editable attributes (employee Id 1; customer first name John; customer last name Doe; discount 0.0%; price 520€) |
| Result:        | The bookings that match the given parameters are displayed.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| Extensions:    | 3a. System shows option to filter through the booking number or customer name<br>   1. Actor enters a customer name (John Doe)<br>   2. System displays matching result (employee Id 1; customer first name <br>     John; customer last name Doe; discount 0.0%; price 520€)                                                                                                                                                                                                                                                                                                    |


| Name:          | Update Booking Information                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Pre-condition: | Agent is logged in and a booking has been created                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| Scenario:      | 1. <u>Search booking</u><br>2. Actor selects a booking (employee Id 1; customer first name John; customer last name Doe; discount 0.0%; price 520€)<br>3. System shows option to update the booking<br>4. Actor chooses the option to update the booking<br>5. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>6. Actor enters new discount (10%)<br>7. System shows an updated price for the booking (468€)<br>8. Actor enters a new employee ID (2)<br>8. System shows option to save the changes<br>9. Actor indicates to save the changes<br>10. System confirms successful change |
| Result:        | The booking information has been changed                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

| Name:          | Update Booking Information Invalid Discount                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| Pre-condition: | Agent is logged in and a booking has been created                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Scenario:      | 1. <u>Search booking</u><br>2. Actor selects a booking (employee Id 1; customer first name John; customer last name Doe; discount 0.0%; price 520€)<br>3. System shows option to update the booking<br>4. Actor chooses the option to update the booking<br>5. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>6. Actor enters new discount in percentage (10.23456789)<br>7. System informs actor to follow this format (00.00)<br>8. System shows option to save the changes<br>9. Actor indicates to save the changes<br>10. System informs about the invalid discount                                                                                                                                                                       |
| Result:        | System informs the actor about invalid discount input.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| Extension:     | 5a. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>    5.1 Actor enters new discount in percentage (ab,c) <br>    5.2 System shows that the discount should only contain numbers and one <br>     point<br>5b. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>    5.1 Actor enters new discount in percentage (.5) <br>    5.2 System shows that the entered discount is not valid<br>5c. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>    5.1 Actor enters new discount in percentage (29.5) <br>    5.2 System shows that the entered discount should not exceed 25%<br>9.1 System informs about remaining invalid input<br>    9.2 Return to step 6 |

| Name:          | Update Booking Information Invalid Employee ID                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Pre-condition: | Agent is logged in and a booking has been created.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| Scenario:      | 1. <u>Search booking</u><br>2. Actor selects a booking (employee Id 1; customer first name John; customer last name Doe; discount 0.0%; price 520€)<br>3. System shows option to update the booking<br>4. Actor chooses the option to update the booking<br>5. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>6. Actor enters new employee ID (Abc)<br>7. System informs actor to only enter digits<br>8. System shows option to save the changes<br>9. Actor indicates to save the changes<br>10. System informs actor about the invalid employee ID |
| Result:        | System informs the actor about invalid input of the employee ID.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
  
| Name:          | Reset Entered Information For Updating Booking                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| Pre-condition: | Agent is logged in and a booking has been created.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| Scenario:      | 1. <u>Search booking</u><br>2. Actor selects a booking (employee Id 1; customer first name John; customer last name Doe; discount 0.0%; price 520€)<br>3. System shows option to update the booking<br>4. Actor chooses the option to update the booking<br>5. System shows the employee ID and the discount to change (employee Id 1; discount 0.0%)<br>6. Actor enters new employee ID (2)<br>7. System shows option to reset changes<br>8. Actor chooses option to reset changes<br>9. System shows the booking with the original information (employee Id 1; customer first name John; customer last name Doe; discount 0.0%; price 520€) |
| Result:        | Entered information for updating the booking are set to the origin.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
## Filter trip search

Name: Filter trip search

Precondition: Agent is logged in

Scenario: 

1. <u>search trip</u>

2. System shows options to filter the search by time of travel and by price(LH726-4hours-400$, LX987-3hours-300$, JD920-2hours-200$…)

3. Agent filters the results by choosing the cheapest and shortest

4. System shows the trips ascending by time of travel(JD920-2hours-200$, LX986-3hours-300$, LH726-4hours-400$…)

Result: System shows the trips ascending by the selected parameter


  

#### Storing new customer information 

Name: Storing new customer information

Precondition: Agent is logged in

Scenario: 

1. System shows option to register a new customer(create new customer…)

2. Agent chooses option to register a new customer

3. System shows fields for entering personal information (Name, last Name, Contact Info…)

4. Agent enters “John”, “Doe”, “123@email.com”

5. Agent confirms the entered information by choosing confirm

6. System stores the customer information

Result: A new customer is registered in the system.

Extensions: none

Exceptions: 5a. Agent confirms information

5.1 System shows error(“This customer already exists!”), because the customer already exists in the system

5.2 <u>edit customer info</u>

    5b.   Agent confirms information

5.1System shows an error(“Error! All fields must be entered!”), because of missing or incorrect information

5.2 back to step 3

  

#### Storing new passenger information 

Name: Storing new passenger information

Precondition: Agent is logged in

Scenario: 

1. System shows option to register a new passenger(create new passenger…)

2. Agent chooses option to register a new passenger

3. System shows fields for entering personal information (Name, last Name, Contact Info…)

4. Agent enters “Jane”, “Doe”, “1234@email.com”

5. Agent confirms the entered information by choosing confirm

6. System stores the customer information

Result: A new customer is registered in the system.

Exceptions: 5a. Agent confirms information

5.1 System shows error(“This passenger already exists!”), because the customer already exists in the system

5.2 <u>edit customer info</u>

    5b.   Agent confirms information

5.1System shows an error(“Error! All fields must be intered!”), because of missing or incorrect information

5.2 back to step 3




| Name:           | Agent Searches Trip                                                                                                                                                                                                                                                                                                                     |
| --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Pre-conditions: | The agent is logged in.                                                                                                                                                                                                                                                                                                                 |
| Scenario:       | 1. System shows option to enter the airport for arrival and destination<br>2. Agent enters start point(Berlin) and destination(Amsterdam)<br>3. System shows option to enter arrival date<br>4. Agent enters the date for arrival(09.05.2024)<br>5. Agent chooses the search option<br>6. System shows trips(Berlin to Shanghai LH726…) |
| Result:         | The system shows the trips according the given airport for arrival and destination and the date.                                                                                                                                                                                                                                        |


| Name:          | Delete customer                                                                                                                                                                                                              |     |
| -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --- |
| Actor:         | Agent                                                                                                                                                                                                                        |     |
| Pre-condition: | Actor is logged in.                                                                                                                                                                                                          |     |
| Scenario:      | 1. System shows option to delete customer<br>2. Actor chooses option to delete customer<br>3. <u>Search customer</u><br>4. Actor chooses **Ibrahim Kouzak**<br>5. System asks to confirm for a deletion<br>6. Actor confirms |     |
| Result:        | The customer **Ibrahim Kouzak** is deleted.                                                                                                                                                                                  |     |


| Name:          | Delete passenger                                                                                                                                                                                                                              |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:         | Agent                                                                                                                                                                                                                                         |
| Pre-condition: | Actor is logged in.                                                                                                                                                                                                                           |
| Scenario:      | 1. System shows option to delete passenger<br>2. Actor chooses option to delete passenger<br>3. <u>Search passenger</u><br>4. Actor chooses the passenger **Ibrahim Kouzak**<br>5. System asks to confirm for a deletion<br>6. Actor confirms |
| Result:        | The passenger **Ibrahim Kouzak** is deleted                                                                                                                                                                                                   |


| Name:     | Log In With Unmatched Password                                                                                                                                                            |
| --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:    | All user                                                                                                                                                                                  |
| Scenario: | 1. Actor opens the application <br>2.System asks to verify actor’s user-name and password<br>3.User provides user-name jack123 and password 1235<br>4. System displays "Invalid Password" |
| Result:   | System displays error message when encountering invalid input                                                                                                                             |

| Name:     | Storing new customer information but customer already exists                                                                                                                                                                                                                                                                                                                                |
| --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:    | Agent                                                                                                                                                                                                                                                                                                                                                                                       |
| Scenario: | 1. System shows option to register a new customer <br>2. Agent chooses option to register a new customer<br>3. System shows fields for entering personal information <br>4. Agent enters personal information (Hans, Peters, Tegelsweg 5, venlo)<br>5. Agent confirms information<br>6. System shows error, because the customer already exists in the system<br> <u>edit customer info</u> |
| Result:   | System displays error message when encountering invalid input                                                                                                                                                                                                                                                                                                                               |

| Name:     | Storing new customer information with incorrect input                                                                                                                                                                                                                                                                                                                                          |     |
| --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --- |
| Actor:    | Agent                                                                                                                                                                                                                                                                                                                                                                                          |     |
| Scenario: | 1. System shows option to register a new customer <br>2. Agent chooses option to register a new customer<br>3. System shows fields for entering personal information <br>4. Agent enters personal information (Hans, Peters, Tegelsweg 5, SJDIjwidj)<br>5. Agent confirms information<br>6. System shows error, because the area the agent provided do not exist<br> <u>edit customer info</u> |     |
| Result:   | System displays error message when encountering invalid input                                                                                                                                                                                                                                                                                                                                  |     |
|           |                                                                                                                                                                                                                                                                                                                                                                                                |     |

| Name:     | Storing new passenger information but passenger already exists                                                                                                                                                                                                                                                                                                                                |
| --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Actor:    | Agent                                                                                                                                                                                                                                                                                                                                                                                         |
| Scenario: | 1. System shows option to register a new passenger<br>2. Agent chooses option to register a new passenger<br>3. System shows fields for entering personal information <br>4. Agent enters personal information (Hans, Peters, Tegelsweg 5, venlo)<br>5. Agent confirms information<br>6. System shows error, because the passenger already exists in the system<br> <u>edit customer info</u> |
| Result:   | System displays error message when encountering invalid input                                                                                                                                                                                                                                                                                                                                 |
|           |                                                                                                                                                                                                                                                                                                                                                                                               |
|           |                                                                                                                                                                                                                                                                                                                                                                                               |

| Name:     | Storing new passenger information with incorrect input                                                                                                                                                                                                                                                                                                                                          |     |
| --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --- |
| Actor:    | Agent                                                                                                                                                                                                                                                                                                                                                                                           |     |
| Scenario: | 1. System shows option to register a new passenger<br>2. Agent chooses option to register a new passenger<br>3. System shows fields for entering personal information <br>4. Agent enters personal information (Hans, Peters, Tegelsweg 5, SJDIjwidj)<br>5. Agent confirms information<br>6. System shows error, because the area the agent provided do not exist<br> <u>edit customer info</u> |     |
| Result:   | System displays error message when encountering invalid input                                                                                                                                                                                                                                                                                                                                   |     |
|           |                                                                                                                                                                                                                                                                                                                                                                                                 |     |

| Name:     | Search customer but customer do not exist                                                                                                                                                                                                                                                                              |     |
| --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --- |
| Actor:    | Agent                                                                                                                                                                                                                                                                                                                  |     |
| Scenario: | 1. System shows option to search for a customer<br>2. Agent indicates interest to search for a customer<br>3. System shows all customer<br>4. Agent enters the Ibrahim Kouzak and 2020-3-30<br>5. Agent confirms information<br>6. System shows error, because the customer do not exist<br> <u>edit customer info</u> |     |
| Result:   | System displays error message when encountering non-exist customer                                                                                                                                                                                                                                                     |     |
|           |                                                                                                                                                                                                                                                                                                                        |     |

| Name:     | Search passenger but passenger do not exist                                                                                                                                                                                                                                                                                 |     |
| --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --- |
| Actor:    | Agent                                                                                                                                                                                                                                                                                                                       |     |
| Scenario: | 1. System shows option to search for a cpassenger<br>2. Agent indicates interest to search for a passenger<br>3. System shows all passenger<br>4. Agent enters the Ibrahim Kouzak and 2020-3-30<br>5. Agent confirms information<br>6. System shows error, because the passenger do not exist<br> <u>edit customer info</u> |     |
| Result:   | System displays error message when encountering non-exist passenger                                                                                                                                                                                                                                                         |     |
|           |                                                                                                                                                                                                                                                                                                                             |     |
|           |                                                                                                                                                                                                                                                                                                                             |     |


--------------------CRUD on Passenger and Customer----------------------------


| Name:       | Create passenger                                                                                                                                                                                                                                                                                                                                                      |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows option to create a passenger<br>2. Agent selects to create a new passenger<br>3. System asks agent to provide a first name, a last name and a birthdate<br>4. Agent provides asked information("new", "client", "2000-01-01")<br>5. Agent confirms information                                                                                        |
| Result:     | System displays success message                                                                                                                                                                                                                                                                                                                                       |
| Exceptions: | 4a. Agent provide 123 as first name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4b. Agent provide 123 as last name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4c. Agent provide 3000-01-01 as birthdate<br>	4.1. System displays invalid date error message<br>	4.2. Go back to step 4 |
|             |                                                                                                                                                                                                                                                                                                                                                                       |

| Name:       | Create customer                                                                                                                                                                                                                                                                                                                                                       |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows option to create a customer<br>2. Agent selects to create a new customer<br>3. System asks agent to provide a first name, a last name and a birthdate<br>4. Agent provides asked information("new", "client", "2000-01-01")<br>5. Agent confirms information                                                                                          |
| Result:     | System displays success message                                                                                                                                                                                                                                                                                                                                       |
| Exceptions: | 4a. Agent provide 123 as first name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4b. Agent provide 123 as last name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4c. Agent provide 3000-01-01 as birthdate<br>	4.1. System displays invalid date error message<br>	4.2. Go back to step 4 |

| Name:       | Edit customer                                                                                                                                                                                                                                                                                                                                                         |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows all customer <br>2. Agent selects the customer to be edited<br>3. System asks agent to provide a first name, a last name and a birthdate<br>4. Agent provides asked information("new", "client", "2000-01-01")<br>5. Agent confirms information                                                                                                       |
| Result:     | System displays success message                                                                                                                                                                                                                                                                                                                                       |
| Exceptions: | 4a. Agent provide 123 as first name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4b. Agent provide 123 as last name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4c. Agent provide 3000-01-01 as birthdate<br>	4.1. System displays invalid date error message<br>	4.2. Go back to step 4 |


| Name:       | Edit passenger                                                                                                                                                                                                                                                                                                                                                        |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows all passenger<br>2. Agent selects the passenger to be edited<br>3. System asks agent to provide a first name, a last name and a birthdate<br>4. Agent provides asked information("new", "client", "2000-01-01")<br>5. Agent confirms information                                                                                                      |
| Result:     | System displays success message                                                                                                                                                                                                                                                                                                                                       |
| Exceptions: | 4a. Agent provide 123 as first name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4b. Agent provide 123 as last name<br>	3.1. System displays invalid input error message<br>	3.2. Go back to step 4<br>4c. Agent provide 3000-01-01 as birthdate<br>	4.1. System displays invalid date error message<br>	4.2. Go back to step 4 |

| Name:       | Search passenger                                                                                                                                                    |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows all passenger <br>2. System shows option to search passenger<br>3. Actor provides the name he wants to search("Gogo")<br>4. Agent confirms searches |
| Result:     | System displays search result(2 results, id1 and id2)                                                                                                               |
| Exceptions: | none                                                                                                                                                                |
|             |                                                                                                                                                                     |

| Name:       | Search customer                                                                                                                                                  |
| ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows all customer<br>2. System shows option to search customer<br>3. Actor provides the name he wants to search("Gogo")<br>4. Agent confirms searches |
| Result:     | System displays search result(2 results, id1 and id2)                                                                                                            |
| Exceptions: | none                                                                                                                                                             |


| Name:       | Delete passenger                                                                                                                                               |
| ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Scenario:   | 1. System shows all passenger <br>2. System shows option to delete passenger<br>3. Actor selects the passenger to be deleted(id1)<br>4. Agent confirms deletes |
| Result:     | System successfully deletes selected passenger                                                                                                                 |
| Exceptions: | none                                                                                                                                                           |

| Name:       | Delete customer                                                                                                                                              |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| Scenario:   | 1. System shows all customer <br>2. System shows option to delete customer<br>3. Actor selects the passenger to be deleted(id1)<br>4. Agent confirms deletes |
| Result:     | System successfully deletes selected passenger                                                                                                               |
| Exceptions: | none                                                                                                                                                         |

###

General Use Cases
- [x] log in
- [x] log out
### Accounting:
- [x] view dashboard
- [x] filter dashboard info
### Admin:
- [x] create account
- [x] update account
- [x] search account
- [x] delete account
### Sales:
- [x] set global discounts
- [x] set price per kilometre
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
- [x] storing new customer info two exceptions (5a, 5b)
- [x] storing passenger information three exceptions (5a,5b,5c)
- [x] edit passenger information (4a)
- [x] cancel booking (4a)