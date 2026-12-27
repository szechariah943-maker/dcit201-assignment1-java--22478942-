# DCIT 201 Assignment 1 — OOP in Java

- Name: Zechariah Samuel Egyei
- Student ID: 22478942
- Repository: https://github.com/szechariah943-maker/dcit201-assignment1-java--22478942-

## How to Compile and Run
- Q1 (Encapsulation): javac *.java && java WalletTest (inside q1-encapsulation/)
- Q2 (Inheritance): javac *.java && java VehicleTest (inside q2-inheritance/)
- Q3 (Polymorphism): javac *.java && java PayrollTest (inside q3-polymorphism/)
- Q4 (Abstraction): javac *.java && java NotificationTest (inside q4-abstraction/)

# DCIT 201 Assignment 1 — OOP in Java

- Name: Zechariah Samuel Egyei
- Student ID: 22478942
- Repository: https://github.com/szechariah943-maker/dcit201-assignment1-java--22478942-

## How to Compile and Run
- Q1 (Encapsulation): javac *.java && java WalletTest (inside q1-encapsulation/)
- Q2 (Inheritance): javac *.java && java VehicleTest (inside q2-inheritance/)
- Q3 (Polymorphism): javac *.java && java PayrollTest (inside q3-polymorphism/)
- Q4 (Abstraction): javac *.java && java NotificationTest (inside q4-abstraction/)

## Outputs

### Question 1 (WalletTest)
Valid deposit (6000.00): true
Invalid deposit (-50.00): false
Invalid deposit (0.00): false
Withdraw with wrong PIN: false
Valid withdraw (1500.00): true
Transfer 1000.00 to wallet2: true
Withdraw larger than balance (9000.00): false
Withdraw breaking daily limit (3000.00): false
Change PIN (wrong old PIN): false
Change PIN (invalid new PIN): false
Change PIN (valid): true
Caught invalid phone number: Phone number must be 10 digits starting with 0.

--- Final Wallets ---
Kelly Mensah (024****567): GHS 3500.00
Joshua Addo (020****543): GHS 1000.00

### Question 2 (VehicleTest)
Reg: GR-1234-24 | Capacity: 15 | Route: Accra - Madina
Fare for 20.0 km: GHS 19.00
---
Reg: GW-4521-23 | Capacity: 4 | A/C: Yes
Fare for 20.0 km: GHS 42.00
---
Reg: GR-8820-25 | Capacity: 45 | Company: STC
Fare for 20.0 km: GHS 40.00
---
Reg: GT-9910-25 | Capacity: 32 | Company: OA Travel | Wi-Fi: Yes
Fare for 20.0 km: GHS 67.50
---
Caught invalid capacity: Capacity must be greater than 0.

### Question 3 (PayrollTest)
ID: STF-001 | Name: David Duval | Role: Salaried | Pay: GHS 3500.00
ID: STF-002 | Name: Lucia Boateng | Role: Hourly | Pay: GHS 4375.00
ID: STF-003 | Name: Jason Asare | Role: Commission | Pay: GHS 3500.00
ID: STF-004 | Name: Cal Hampton | Role: Intern | Pay: GHS 800.00
Total Payroll: GHS 12175.00

--- Role Breakdown ---
Hourly Total: GHS 4375.00
Commission Total: GHS 3500.00

--- Type Check with instanceof ---
Lucia Boateng worked 170.0 hrs at GHS 25.00/hr

### Question 4 (NotificationTest)
Scheduled before send: true (2026-12-28T09:00)
Scheduled after cancel: false
Rescheduled: true (2026-12-28T10:30)
Before -> [PENDING] To: latrell@ug.edu.gh | Message: Assignment 1 Q4 ready for review.
Sending EMAIL to latrell@ug.edu.gh | Subject: DCIT 201 Lab | Body: Assignment 1 Q4 ready for review.
After  -> [SENT] To: latrell@ug.edu.gh | Message: Assignment 1 Q4 ready for review.
---
Before -> [PENDING] To: moni@example.com | Message: Hope your week is going well.
Dispatching scheduled email (slot: 2026-12-28T10:30)...
Sending EMAIL to moni@example.com | Subject: Check-in | Body: Hope your week is going well.
After  -> [SENT] To: moni@example.com | Message: Hope your week is going well.

## In Your README Answers

### Question 1: Encapsulation (MoMoWallet)
Prompt: Explain why the class has no setBalance() and no getPin(), and what could go wrong if balance were public.

Answer:
MoMoWallet has no setBalance() because every balance change must go through deposit(), withdraw(), or transfer(), which enforce positive amounts, PIN verification, sufficient funds, the GHS 5000.0 daily limit, and transactionCount updates. It has no getPin() so the PIN cannot be read or exposed outside the class. If balance were public, any external code could overwrite it directly—setting negative balances, inventing funds, bypassing DAILY_LIMIT, or skipping transaction tracking.

### Question 2: Inheritance (Transport Fares)
Prompt: Draw the class hierarchy as a simple text diagram. Then try to override getRegistrationNumber() in Taxi, paste the compiler error, and explain it.

Answer:
              Vehicle
       :         :         :
  .....:         :         :.....
  v              v               v
Trotro         Taxi       IntercityBus
                                 :
                                 :.....
                                      v
                                   VipBus

Compiler error when attempting to override getRegistrationNumber() in Taxi:
Taxi.java:<line>: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final

Explanation:
Marking getRegistrationNumber() as final in Vehicle locks its implementation so subclasses can inherit and call it, but cannot replace or alter how the registration number is returned.

### Question 3: Polymorphism (Staff Payroll)
Prompt: Say which parts of your code show compile-time polymorphism and which show run-time polymorphism. Explain why each employee prints the correct role even though the array type is Employee[].

Answer:
- Compile-time polymorphism (static binding): The overloaded methods Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent), where the compiler picks the right version based on the arguments passed.
- Run-time polymorphism (dynamic dispatch): Calling calculatePay(), getRole(), and toString() on elements in Employee[], where the JVM calls the overridden method belonging
## In Your README Answers

### Question 1: Encapsulation (MoMoWallet)
MoMoWallet has no setBalance() because every balance change must go through deposit(), withdraw(), or transfer(), which enforce positive amounts, PIN verification, sufficient funds, the GHS 5000.0 daily limit, and transactionCount updates. It has no getPin() so the PIN cannot be read or exposed outside the class. If balance were public, any external code could overwrite it directly—setting negative balances, inventing funds, bypassing DAILY_LIMIT, or skipping transaction tracking.

### Question 2: Inheritance (Transport Fares)
Answer:
              Vehicle
       :         :         :
  .....:         :         :.....
  v              v               v
Trotro         Taxi       IntercityBus
                                 :
                                 :.....
                                      v
                                   VipBus

Compiler error when attempting to override getRegistrationNumber() in Taxi:
Taxi.java:<line>: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final

Explanation:
Marking getRegistrationNumber() as final in Vehicle locks its implementation so subclasses can inherit and call it, but cannot replace or alter how the registration number is returned.

### Question 3: Polymorphism (Staff Payroll)

Answer:
- Compile-time polymorphism (static binding): The overloaded methods Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent), where the compiler picks the right version based on the arguments passed.
- Run-time polymorphism (dynamic dispatch): Calling calculatePay(), getRole(), and toString() on elements in Employee[], where the JVM calls the overridden method belonging to the actual object type (HourlyEmployee, CommissionEmployee, Intern, or Employee) at run time.
- Why each employee prints the correct role: Employee.toString() calls getRole() and calculatePay() instead of reading raw fields. Because the JVM resolves overridden methods based on the actual object stored at each index of Employee[], each subclass prints its own role and pay.

### Question 4: Abstraction (Student Notification Service)

Answer:
Compiler error when trying new Notification(...) in main:
NotificationTest.java:<line>: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification(...);
                         ^

Explanation:
Notification is declared abstract because it represents a general notification template rather than a complete channel, so Java prevents creating an instance of it directly.

Why Notification is an abstract class and Schedulable is an interface:
Notification is an abstract class because it shares state (private final recipient and message fields), a constructor, getters, and the concrete final send() method across all notification types. Schedulable is an interface because scheduling is an optional capability that only some channels support (SmsNotification and EmailNotification implement it, while PushNotification does not).

## AI Usage
Used AI tools to explain OOP concepts, review compiler errors, and format this README; code was written and tested locally by me.