# dcit201-assignment1-java-22478408
Full Name: Ebenezer Asamoah Adjei

Student ID: 22478408

Public Repository Link: 

How to Run Each Question

Question 1: Encapsulation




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
