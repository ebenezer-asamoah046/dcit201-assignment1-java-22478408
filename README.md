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
