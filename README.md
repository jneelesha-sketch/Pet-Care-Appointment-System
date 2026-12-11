# Pet Care Appointment System (PCAS)
Java Swing desktop application for registering pets and managing veterinary appointments.

## Requirements
JDK 17 or later. No external dependencies or database server.

## Run from source
```bash
javac -d out src/com/pcas/app/*.java
java -cp out com.pcas.app.Main
```
## Run JAR
```bash
java -jar PCAS.jar
```
## Data files
The program creates `data/pets.csv` and `data/appointments.csv` in the current working directory.

## Features
Pet registration/edit/delete; owner details; appointment booking, rescheduling and cancellation; appointment status; search; CSV persistence; validation; veterinarian slot conflict checking.

## OOP
Encapsulation: private fields in Pet and Appointment.
Abstraction: generic Storage interface.
Inheritance: PetCareFrame extends JFrame.
Polymorphism: CsvStorage implements Storage<T>.
Overloading: constructors in Pet and Appointment.
Overriding: Swing frame inheritance and interface implementation.
Collections: ArrayList and List.
Exception handling: validation, parsing and file I/O.
