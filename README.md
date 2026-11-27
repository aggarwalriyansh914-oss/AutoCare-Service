# AutoCare Service Portal

A Java command-line app for a vehicle service center. It follows a car or bike service from registration to the final bill.

**Built with:** Java · OOP · Java Collections

## What it does

- Register a customer and their vehicle together. Returning customers can reuse a registered vehicle or add another one.
- Create a service request and see the estimated cost for a job such as an oil change or a full service.
- Choose an available mechanic and track the request: **Pending → In Progress → Completed**.
- Print the final bill in the terminal and look up completed services by vehicle number.

## Run locally

1. Install a Java Development Kit (JDK). **JDK 17** is a good choice.
2. Open a terminal in the folder that contains `Main.java` and the other Java source files. In VS Code, right-click that folder and select **Open in Integrated Terminal**.
3. Run these commands:

```bash
javac *.java
java Main
```

The first command compiles the code. The second opens the AutoCare menu. No database or extra libraries are needed.

## Try it in one minute

Choose **1** to register a customer and vehicle. Select **Yes** when asked to create a service request. Back at the main menu, choose **3** to assign a mechanic, **5** to complete the service and print the bill, and **6** to view the vehicle's service history.

## How the code is organized

| Files | What they do |
| --- | --- |
| `Main.java`, `ServiceCenter.java` | Show the menu and manage the service center's records. |
| `Vehicle.java`, `Car.java`, `Bike.java` | Share common vehicle details and calculate charges by vehicle type. |
| `Customer.java`, `Mechanic.java`, `ServiceRequest.java` | Represent the customer, mechanic, and service job. |

**Note:** Records are kept in memory and reset when the app closes.
