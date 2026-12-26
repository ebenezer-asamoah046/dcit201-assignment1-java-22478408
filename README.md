# dcit201-assignment1-java-22478408
Full Name: Ebenezer Asamoah Adjei

Student ID: 22478408

Public Repository Link: https://github.com/ebenezer-asamoah046/dcit201-assignment1-java-22478408.git

# How to Run Each Question
Question 1:
javac *.java
java WalletTest

Question 2:
javac *.java
java VehicleTest

Question 3:
javac *.java 
java PayrollTest

Question 4:
javac *.java 
java NotificationTest

# Output of Each Question
Question 1 (Encapsulation):
Output:
Invalid phone number: Invalid details
true
false
true
false
true
false
true
false
false
true
Ebenezer Asamoah (054****562): GHS 295.00
Hannah Pascal (054****556): GHS 130.00

Question 2 (Inheritance):
Output:
Reg: GR-4578-26 | Capacity: 8
Transport Fare: 75.00
Reg: GH-4543-26 | Capacity: 10 | Route: Accra-Kumasi
Transport Fare: 36.00
Reg: ER-4383-26 | Capacity: 4 | A/C: No
Transport Fare: 60.00
Reg: WD-4584-25 | Capacity: 20 | Company: MetroMass
Transport Fare: 80.00
Reg: CE-3436 | Capacity: 35 | Company: TransitBus | Has Wifi: Yes
Transport Fare: 180.00

Question 3 (Polymorphism):
Output:
Staff ID: 2458 | Name: Ebenezer | Role: Salaried | Pay: 2000.00
Staff ID: 1453 | Name: Deborah | Role: Hourly | Pay: 3500.00
Staff ID: 3538 | Name: Sarah | Role: Commission | Pay: 540.00
Staff ID: 4853 | Name: Amos | Role: Intern | Pay: 1200.00
Total Payroll: 7240.0
200.0
600.0
Fixed amount
Hours worked: 170.0
Sales Total: 200.0
Fixed amount
Failed: Monthly salary cannot be negative.
Failed: Hours worked cannot be negative.

Question 4 (Abstraction):
Output:
Push | Recipient: tok_241234567 | Message: Your account has been credited... | Cost: GHS 0.00
Invalid Recipient
Email | Recipient: ebenezer123@gmail.com | Message: Welcome to our platform. Your ... | Cost: GHS 0.00
SMS | Recipient: 0551234567 | Message: Dear customer, your account ha... | Cost: GHS 0.10
Total cost: GHS 0.10
Email scheduled for ebenezer123@gmail.com at 2026-12-27 09:00
SMS scheduled for 0551234567 at 2026-12-27 09:00

# AI assistance was used
AI was used to explain the concept that I did not get it and also to understand why certain works in the program.

Question 1: Encapsulation
There is no setBalance() to prevent direct changes to the balance but should be change through deposit() and withdraw(), and no getPin() to protect the PIN. If balance and pin were public, anyone could change it without permission.



Question 2: Inheritance
Simple class hierarchy diagram
                 Vehicle
                /   |    \ 
          Trotro  Taxi  IntercityBus
                              |
                            VipBus
                            
Error: Cannot override the final method from Vehicle
In the class Vehicle(base class) the method getRegistrationNumber() has be declared final which cannot be overridden by any subclasses(including Taxi). Therefore, Taxi cannot provide its own implementation of this method.

Question 3: Polymorphism
Compile-time polymorphism: calculateBonus()
Run-time polymorphism: calculatePay() and getRole()

In an Inheritance a superclass reference (Employee) can refer to the objects of its subclasses (HourlyEmployee, CommissionEmployee and Intern). It allows employee objects to store in a single Employee[] array. Each object prints it role due run-time polymorphism of getRole() belong to the actual object.

Question 4: Abstraction
Error: Cannot instantiate the type Notification
The Notification class is an abstract class, meaning it cannot be instantiated directly. It serves as a blueprint for its subclasses, such as PushNotification, EmailNotification and SmsNotification.
