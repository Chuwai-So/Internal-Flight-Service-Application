### General:

1.Log in

Name: Log In as Agent

Scenario: 1. Actor opens the application 

  2.System asks to verify actor’s user-name  and password

  3.User provides user-name(jack123) and password(1234)

  4. System verify the given information

    5. If all information checks out, system allows access to the user

Result: User successfully logged in.

Extensions: None

Exceptions: 3.User provides user-name(jack123) and password(1235)

3.1 System displays related error messages(“Wrong Password”)

3.2 go back to step 2.

1. Log off

Name: Log Out the Application

Precondition: User is logged in

Description: User of the Application logs out

    Scenario: 1. System shows the option for actor to leave the application 

            2. Actor confirms to leave the application

            3. System will display message(“Logged Off”) showing the actor has left the application

    Result: User has left the application

    Extensions: None

    Exceptions: None

  

  

———————————————————————————————————

### Sales Employee:

  1.Search Trip

Name: Agent Search trip

Precondition: The agent is logged in.

Scenario: 

1. System shows option to enter the airport for arrival and destination

3. Agent enters start point(Berlin) and destination(Amsterdam)

4. System shows option to enter arrival date

5. Agent enters the date for arrival(09.05.2024)

6. Agent chooses the search option

7. System shows trips(Berlin to Shanghai LH726…)

Result: The system shows the trips according the given airport for arrival and 

destination and the date.

Extensions: none

Exceptions: none



———————————————————————————————————

### Admin


———————————————————————————————————

## Accounting

### View Dashboard

Name: View Dashboard
Precondition: Actor logged in
Scenario: 1. Actor shows interest in viewing the dashboard
		2. System shows the Dashboard (**10% of the flights are sold, Revenue/Profit: 1 Mio.€/180k€**)
Result: Accounting manager sees the dashboard
Exception: none
Extension: none

### Filter Dashboard

Name: Filter Dashboard
Precondition: Actor logged in
Scenario: 1. <u>view dashboard</u>
        2. System shows option to filter by timeframe
        3. Actor enters the timeframe **January-February**
        4. System shows the information for the entered timeframe (**January-February, 25% of the flights are sold, Revenue/Profit: 200k€/45k€**)
