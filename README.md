Car Rental System

A menu-driven Java console application for a specialty performance car rental shop, built for the IT-OOPROG21 final semester project.

Course: IT-OOPROG21 (Object-Oriented Programming)

Section: 2E

Members:
Member 1 Jonathan B. Lagura
Member 2 Alexie Guardiano


FEATURES

View Car Fleet: Displays all sample cars loaded in an array (Car[]) at startup, including Car ID, model, vehicle type, daily rental rate, and current availability status (Available / Rented).
Rent a Car: Allows a customer to select an available car by ID and specify the number of rental days.
Input & Business Rule Validation:
Rejects unknown or non-existent Car IDs.
Rejects cars that are already marked Rented.
Rejects rental durations less than 1 day (days < 1) and non-numeric inputs without crashing.
Type-Specific Fee Computation: Calculates the total rental fee using (dailyRate * days) + typeCharge, where each vehicle subclass defines its own extra charge:
Toyota GT86 (Sports Coupe): Handling fee
Ford Mustang (Muscle Car): Performance fee
Nissan Skyline GT-R R34 (Performance): Collector deposit
Status Update & Rental Summary: Marks the rented car as Rented (reflected immediately when viewing the fleet again) and prints an itemized rental summary.

HOW TO COMPILE AND RUN

Prerequisites

Java Development Kit (JDK 11 or higher)

Steps

1. Open a terminal or command prompt inside the project folder containing the .java files.
2. Compile all Java source files:
3. javac *.java
4. Run the application:
5. java CarRentalApp

Class Diagram
 <<interface>>
                  Rentable
        +---------------------------+
        | + rent(days: int): double |
        | + returnCar(): void       |
        +---------------------------+
                      ^
                      | (implements)
        +------------------------------------+
        | <<abstract>> Car                   |
        +------------------------------------+
        | - carId: String                    |
        | - model: String                    |
        | - type: String                     |
        | - dailyRate: double                |
        | - status: String                   |
        +------------------------------------+
        | + calculateFee(days: int): double* |
        | + getExtraCharge(): double*        |
        | + rent(days: int): double          |
        | + returnCar(): void                |
        | + displayInfo(): void              |
        | + isRented(): boolean              |
        | # markRented(): void               |
        +------------------------------------+
             ^            ^             ^
             | (extends)  | (extends)   | (extends)
  +--------------+  +--------------+  +------------------+
  | ToyotaGT86   |  | FordMustang  |  | SkylineGTRR34    |
  +--------------+  +--------------+  +------------------+
  | - handlingFee|  | - performance|  | - collector      |
  |              |  |   Fee        |  |   Deposit        |
  +--------------+  +--------------+  +------------------+
  | + calculate  |  | + calculate  |  | + calculate      |
  |   Fee(days)  |  |   Fee(days)  |  |   Fee(days)      |
  +--------------+  +--------------+  +------------------+

        +------------------------------------+
        | CarRentalApp                       |
        +------------------------------------+
        | + main(args: String[]): void       |
        | - listCars(fleet: Car[]): void     |
        | - findCarById(...): Car            |
        | - processRental(...): void         |
        +------------------------------------+



 Member Contributions

 Assigned Classes & Responsibilities

Member 1: Jonathan B. Lagura

   Designed and implemented `Rentable.java`, abstract class `Car.java`, and subclass `ToyotaGT86.java`
   Handled repository file uploads/updates (`CarRentalApp.java` and `README.md`)
   
Member 2: Alexie Guardiano

   Designed and implemented vehicle subclasses `SkylineGTRR34.java` and `FordMustang.java`
   Contributed to application workflow/logic (`CarRentalApp.java`—startup array initialization, main menu loop, input validation, rental workflow, and summary output) and `README.md` documentation
   

