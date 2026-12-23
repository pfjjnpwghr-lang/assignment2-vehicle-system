# **Vehicle Management System**

## **1. Introduction**

For this assignment, I created a Vehicle Management System using Java. The program manages different types of vehicles and stores information about their drivers.

The purpose of this project is to practice object-oriented programming concepts, including inheritance, abstraction, encapsulation, aggregation, and method overriding.

The system includes three types of vehicles: Car, Motorcycle, and Truck.

## **2. Program Structure**

The project consists of six Java classes.

### **Vehicle.java**

Vehicle is an abstract superclass. It contains common information about vehicles, including brand and year.

It has two abstract methods: `startEngine()` and `stopEngine()`. These methods are implemented in the subclasses. It also contains the concrete method `displayInfo()`.

### **Car.java**

Car is a subclass of Vehicle. It has two additional fields: doors and fuelType. It implements its own versions of the engine methods.

### **Motorcycle.java**

Motorcycle extends Vehicle and has an additional field called hasSidecar. It also overrides the engine methods.

### **Truck.java**

Truck extends Vehicle and contains two additional fields: capacity and numAxles. It provides its own implementations of the engine methods.

### **Driver.java**

Driver stores information about a driver, including their name and license number. Driver objects are assigned to vehicles. One driver can be connected to multiple vehicles.

### **Main.java**

Main is the starting point of the program. It creates objects of Car, Motorcycle, and Truck, assigns drivers to them, and stores all vehicles in an array. A loop is used to display information about each vehicle and its driver.

## **3. Object-Oriented Programming Concepts**

The project demonstrates the following OOP concepts:

- **Inheritance:** Car, Motorcycle, and Truck inherit common fields and methods from Vehicle.
- **Abstraction:** Vehicle is an abstract class that defines common methods for all vehicle types.
- **Encapsulation:** Private and protected access modifiers are used to control access to class fields.
- **Method Overriding:** Each subclass provides its own implementation of startEngine() and stopEngine().
- **Aggregation:** The same Driver object can be associated with multiple Vehicle objects.
- **Constructor Chaining:** The super() keyword calls the constructor of the parent class.

## **4. How to Run the Program**

The program can be launched using IntelliJ IDEA.

1. Open the project in IntelliJ IDEA.
2. Open Main.java.
3. Find the main() method.
4. Click the green Run button.
5. Check the output in the console.

The program displays vehicle information, engine status, and driver details.

## **5. Testing Results**

The program was tested using three different vehicle objects.

The following results were checked:

- Creation of Car, Motorcycle, and Truck objects.
- Correct execution of engine methods.
- Display of vehicle information.
- Storage of different vehicle types in one Vehicle array.
- Processing of all objects using a loop.
- Display of driver information.
- Handling of null driver references.

All three vehicle objects were successfully created and processed.

## **6. Reflection**

During this assignment, I practiced using inheritance and abstraction in Java. I learned how a superclass can contain common fields and methods that can be reused by different subclasses. This helped make the program more organized and reduced repeated code.

I also practiced method overriding and using the super keyword in constructors. One of the challenges was understanding the difference between private and protected access modifiers. I learned that private fields are accessible only inside their own class, while protected fields can also be accessed by subclasses. The assignment helped me understand how different classes interact in an object-oriented program.

## **7. Conclusion**

The Vehicle Management System demonstrates the use of object-oriented programming principles in Java. It allows different vehicle objects to share common functionality while keeping their individual characteristics. The program successfully displays vehicle and driver information using inheritance, abstraction, and aggregation.