# OOP Lab Semester 3

Object-Oriented Java Programming Lab programs and outputs (Semester 3, BMSCE).

## Programs

| Program | Topic | Source |
| :--- | :--- | :--- |
| [Program 1](./Program%201) | Classes, Objects, Methods, Constructors & 1D Array (`Student`) | [StudentDemo.java](./Program%201/StudentDemo.java) |
| [Program 2](./Program%202) | Constructors, Method Overloading, Returning Objects & `static` (`Book`) | [BookDemo.java](./Program%202/BookDemo.java) |
| [Program 3a](./Program%203a) | Abstract Classes, Inheritance & Dynamic Method Dispatch (`EnergySource`) | [EnergySourceDemo.java](./Program%203a/EnergySourceDemo.java) |
| [Program 3b](./Program%203b) | Interfaces, `default`/`static` Interface Methods & Runtime Polymorphism (`ParkingCharge`) | [ParkingChargeDemo.java](./Program%203b/ParkingChargeDemo.java) |
| [Program 4](./Program%204) | Packages & Member Access (`transaction` & `reports`) | [BankApplication.java](./Program%204/BankApplication.java) |
| [Program 5](./Program%205) | Exception Handling, Multiple `catch`, `finally` & Custom Exception (`RailwayReservation`) | [RailwayReservationDemo.java](./Program%205/RailwayReservationDemo.java) |
| [Program 8](./Program%208) | String Handling Operations (`StudentEmailOperations`) | [StudentEmailOperations.java](./Program%208/StudentEmailOperations.java) |
| [Program 9](./Program%209) | Multithreading, Race Condition & Synchronization (`BusReservationSimulation`) | [BusReservationSimulation.java](./Program%209/BusReservationSimulation.java) |
| [Program 10](./Program%2010) | Enumerations, Type Wrappers & Autoboxing/Unboxing (`ExamResultSystem`) | [ExamResultSystem.java](./Program%2010/ExamResultSystem.java) |
| [Program 11](./Program%2011) | Generics (`PatientRecord<T1, T2>`) & `BufferedReader` I/O | [HospitalPatientSystem.java](./Program%2011/HospitalPatientSystem.java) |
| [Program 12a](./Program%2012a) | Collections: `LinkedList` (`BusRouteManagement`) | [BusRouteManagement.java](./Program%2012a/BusRouteManagement.java) |
| [Program 12b](./Program%2012b) | Collections: `ArrayList`, `HashMap` & `Iterator` (`CollegePlacementSystem`) | [CollegePlacementSystem.java](./Program%2012b/CollegePlacementSystem.java) |

*(Programs 6 and 7 are Open-Ended Exercises and CIE Lab Test-1, skipped from this repository.)*

## How to Compile and Run

For single-file programs (e.g., `Program 1`):

```bash
cd "Program 1"
javac StudentDemo.java
java StudentDemo
```

For `Program 4` (multi-package):

```bash
cd "Program 4"
javac transaction/Account.java reports/TransactionReport.java BankApplication.java
java BankApplication
```
