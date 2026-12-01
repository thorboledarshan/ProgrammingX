/* 
    ParkingLot Automation System

    Step 1 : Create required enums
    Step 2 : Vehicle Hierarchy creation
    Step 3 : VehicleFactory creation(Factory creation)
    Step 4 : ParkingSpot Hirrarchy
    Step 5 : ParkingObserver class
    Step 6 : ParkingFloor class
    Step 7 : ParkingDisplayBoard class (Observer pattern)
    Step 8 : ParkingStrategy class (Strategy pattern)
    Step 9 : PricingStategy class (Strategy pattern)
    Step 10 : PaymentStrategy class
    Step 11 : ParkingTicket class
    Step 12 : EntryGate class
    Step 13 : ExitGate class
    Step 14 : ParkingLot class(Singleton Pattern)
    Step 15 : Main class (Controller)


*/

import java.util.*;
import java.time.Duration;
import java.time.LocalDateTime;

////////////////////////////////////////////////////////////////////
// Step 1 : Create enums
// It is used to create fixed constants which are required
// throughout the project.
////////////////////////////////////////////////////////////////////

//Represents differnet types of vehicles supported by project
enum VehicleType
{
    BIKE,
    CAR,
    TRUCK
}

//Represents different type of parking spots
enum SpotType
{
    BIKE,
    CAR,
    TRUCK
}

//Represents current state of parking ticket
enum TicketStatus
{
    ACTIVE,
    CLOSED
}

class program996
{
    public static void main(String A[])
    {

    }
}