# Sample Defect Reports (Jira)



This document contains sample defects identified during manual testing

of the Flight Booking System project. Defects were logged in Jira and

are documented here for portfolio purposes.



---



## Bug 1: User can navigate to passenger details page with invalid Origin and Destination

### Description
When the user performs a flight search with invalid Origin and Destination, the system navigates the user to the passenger details page instead of displaying an error.



\*\*Module:\*\* Flight Search  

\*\*Severity:\*\* High  

\*\*Priority:\*\* High  



### Preconditions

- User is logged in
- User is on Flight Search page



### Steps to Reproduce

1. Navigate to Flight search screen

2. Select Return trip type

3. Select the same Origin and Destination

4.Select valid Departing and Returning Date

5. Click Continue button



### Expected Result

Flight search results not proceed and appropriate validation error message should be displayed



### Actual Result

Flight search results are displayed and clicking continue button navigates user to the passenger details page without proceed any error messages



### Status

Open


\### Test Case Reference:
TC_14

### Related Story:

AT-8



---



## Bug 2: User can navigate to passenger details page with invalid Date on one way trip 

###### 

### Description

When the user performs a flight search with invalid Departing date, the system navigates the user to the passenger details page instead of displaying an error and shows flight search result.







\*\*Module:\*\* Flight Search

\*\*Severity:\*\* High

\*\*Priority:\*\* High



### Preconditions

- User is logged in
- User is on Flight Search page


### Steps to Reproduce

1. Navigate to Flight search screen

2. Select one way trip type

3. Select valid Origin and Destination

4. Select invalid departing date (a day that is already passed)

5. Click Continue button



### Expected Result

Flight search results not proceed and appropriate validation error message should be displayed.



### Actual Result

Flight search results are displayed and clicking continue button navigates user to the passenger details page without proceed any error messages



### Status

Open



### Test Case Reference
TC_15

### Related Story


AT-8

___ 



## Bug 3: Passenger details form allows invalid inputs and proceeds to payment

###### 

### Description

When the user fill the first or last name with invalid input, system submits this inputs and proceeds to the payment.







\*\*Module:\*\* Passenger Details

\*\*Severity:\*\* High

\*\*Priority:\*\* High



### Preconditions

- User chooses a flight trip
- User is on Passenger Details page


### Steps to Reproduce

1. Navigate to passenger details screen

2. Write invalid first name and/or last name

3. Click the next button


### Expected Result

Passenger details are not submitted and appropriate validation error is displayed without navigating to payment page.


### Actual Result

Passenger details are submitted and system navigates to the payment



### Status

Open



### Test Case Reference
TC_26, TC_27, TC_28


### Related Story

AT-23

---




## Bug 4: Passenger details form proceeds to payment when first name field is empty

###### 

### Description

When the user keeps the first name field empty, system is navigated to payment without displaying error.





\*\*Module:\*\* Passenger Details

\*\*Severity:\*\* High

\*\*Priority:\*\* High



### Preconditions

- User chooses a flight trip
- User is on Passenger Details page

### Steps to Reproduce

1. Navigate to passenger details screen
2. Keep the first name field empty
3. Enter valid last name
4. Click the next button



### Expected Result

Passenger details are not submitted and appropriate error is displayed without navigating to payment page.


### Actual Result

Passenger details are submitted and system navigates to the payment



### Status

Open



### Test Case Reference
TC_29



### Related Story

AT-24

---

## Bug 5: Payment is proceed with invalid mandatory card fields

###### 

### Description

When the user performs payment with invalid validation card details, system proceed the payment.



\*\*Module:\*\* Payment \& Confirmation

\*\*Severity:\*\* High

\*\*Priority:\*\* High



### Preconditions

- User Enters passenger details
- User is on Payment page

### Steps to reproduce

1. Navigate to payment page
2. Select card payment type
3. Enter invalid input in one or more field in card details
4. click “pay now” button



### Expected Result

System should block payment and appropriate validation error message is displayed indicating invalid input in card details.



### Actual Result

System proceeds with payment and flight details is displayed.



### Status

Open



### Test Case Reference
TC_37: invalid card holder’s name

TC_38: invalid card number

TC_39: invalid expiry date

### Related Story

AT-29

---

## Bug 6: Payment is proceed with missing mandatory card fields

###### 

### Description

When the user performs payment with missing one or more card details inputs, system proceed the payment.



\*\*Module:\*\* Payment \& Confirmation

\*\*Severity:\*\* High

\*\*Priority:\*\* High



### Preconditions

- User Enters passenger details
- User is on Payment Page

### Steps to Reproduce


1. Navigate to payment page

2. Select card payment type
3. Leave one or more mandatory fields empty (Card Type , Card Holder’s Name, Card Number)

4. click “pay now” button



### Expected Result

System should block payment and appropriate  error message is displayed indicating missing input in card details.


### Actual Result

System proceeds with payment and flight details is displayed.


### Status

Open



### Test Case Reference
TC_40: missing card payment type

TC_41: missing card holder’s name

TC_42: missing card number


### Related Story

AT-30





