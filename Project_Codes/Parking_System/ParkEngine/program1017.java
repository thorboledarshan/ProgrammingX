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
    Step 10 : PaymentStrategy class (Strategy pattern)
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

////////////////////////////////////////////////////////////////////
// Step 2 : Create Vehicle class hierarchy
// It is used to create multiple types of classes which represents 
// the type of vehicles.
// Concepts : Abstractin,Inheritance,Polymorphism,Encapsulation
////////////////////////////////////////////////////////////////////

//class which represents a generic vehicle type
abstract class Vehicle 
{
    //Abstracted(hidden) characterstics of class
    private String vehicleNumber;

    private VehicleType vehicleType;

    //parameterized constructor
    public Vehicle(String vehicleNumber, VehicleType vehicleType)
    {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    //concrete getter method
    public String getVehicleNumber()
    {
        return this.vehicleNumber;
    }

    //concrete getter method
    public VehicleType getVehicleType()
    {
        return this.vehicleType;
    }

    //every concrete class will provide its own defination
    public abstract void display();

}

//class which represents the vehicletype as Bike
class Bike extends Vehicle
{
    //parameterised constructor
    public Bike(String vehicleNumber)
    {
        //calls vehicle class constructor
        super(vehicleNumber,VehicleType.BIKE);
    }

    //Method overriding
    @Override
    public void display()
    {
        System.out.println("Bike : "+getVehicleNumber());
    }
}

//class which represents the vehicletype as Car
class Car extends Vehicle
{
    //parameterised constructor
    public Car(String vehicleNumber)
    {
        //calls vehicle class constructor
        super(vehicleNumber,VehicleType.CAR);
    }

    //Method overriding
    @Override
    public void display()
    {
        System.out.println("Car : "+getVehicleNumber());
    }
}

//class which represents the vehicletype as Truck
class Truck extends Vehicle
{
    //parameterised constructor
    public Truck(String vehicleNumber)
    {
        //calls vehicle class constructor
        super(vehicleNumber,VehicleType.TRUCK);
    }

    //Method overriding
    @Override
    public void display()
    {
        System.out.println("Truck : "+getVehicleNumber());
    }
}

////////////////////////////////////////////////////////////////////
// Step 3 : Create VehicleFactory class 
// It is used to centralised the creation of vehicle objects.
// Concepts : Factory Design Pattern
////////////////////////////////////////////////////////////////////

class VehicleFactory
{
    //create and returns the desired class object
    public static Vehicle createVehicle(VehicleType type, String number)
    {
        switch(type)
        {
            case BIKE:
                return new Bike(number);

            case CAR:
                return new Car(number);

            case TRUCK:
                return new Truck(number);

            default:
                throw new IllegalArgumentException("Invalid vehicle type");
        }
    }
}

////////////////////////////////////////////////////////////////////
// Step 4 : Create ParkingSpot Hierarchy 
// It is used to create hierarchy of parking spot
// Concepts : Abstractin,Inheritance,Polymorphism,Encapsulation
////////////////////////////////////////////////////////////////////

abstract class ParkingSpot
{
    //unique number for parking spot(Primary key)
    private int spotNumber;

    //Type of parking spot
    private SpotType spotType;

    //indicates whether spot is cureently occupied or not.
    private boolean occupied;

    //stores information about vehicle
    private Vehicle vehicle;

    //parameterised constructor
    public ParkingSpot(int spotNumber, SpotType spotType)
    {
        this.spotNumber = spotNumber;
        this.spotType = spotType;

        //Initiaslised with default value
        this.occupied = false;
        this.vehicle = null;
    }

    public int getSpotNumber()
    {
        return this.spotNumber;
    }

    public SpotType getSpotType()
    {
        return this.spotType;
    }

    public boolean isOccupied()
    {
        return this.occupied;
    }

    public Vehicle getVehicle()
    {
        return this.vehicle;
    }

    //It is used to park the vehicle
    public void parkVehicle(Vehicle vehicle)
    {
        if(this.occupied == true)
        {
            throw new RuntimeException("Parking spot is already occupied");
        }
        else 
        {
            this.vehicle = vehicle;
            this.occupied = true;
        }
    }

    public Vehicle removeVehicle()
    {
        if(this.occupied == true)
        {
            Vehicle temp = vehicle;

            this.vehicle = null;

            this.occupied = false;

            return temp;
        }
        else 
        {
            throw new RuntimeException("Parking spot is already occupied"); 
        }
    }

    //This method decides whether we can park vehicle in the spot or not
    public abstract boolean canFitVehicle(Vehicle vehicle);

    public void display()
    {
        System.out.println("Spot : "+spotNumber+" ["+ spotType +"]");

        if(this.occupied == true)
        {
            System.out.println("Occupied by : "+vehicle.getVehicleNumber());
        }
        else 
        {
            System.out.println("Spot is available");
        }
    }

} //end of ParkingSpot class

class BikeSpot extends ParkingSpot
{
    public BikeSpot(int spotNumber)
    {
        super(spotNumber,SpotType.BIKE);
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType() == VehicleType.BIKE)
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}

class CarSpot extends ParkingSpot
{
    public CarSpot(int spotNumber)
    {
        super(spotNumber,SpotType.CAR);
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType() == VehicleType.CAR)
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}

class TruckSpot extends ParkingSpot
{
    public TruckSpot(int spotNumber)
    {
        super(spotNumber,SpotType.TRUCK);
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType() == VehicleType.TRUCK)
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}

////////////////////////////////////////////////////////////////////
// Step 5 : Create ParkingObserver class 
// It is used to automatically update display board when the parking
// availability changes.
// Concepts : Factory Design Pattern
////////////////////////////////////////////////////////////////////

interface ParkingObserver 
{
    void update();
}

////////////////////////////////////////////////////////////////////
// Step 6 : Create ParkingFloor class 
// It is used to manage parking floor
// Concepts : Composition, ArrayList,Object Mangement.
////////////////////////////////////////////////////////////////////

class ParkingFloor
{
    //Unique floor number
    private int floorNumber;

    //Collection of all parking spots
    private List <ParkingSpot> parkingSpots;

    //collection of observers registered for the floor
    private List <ParkingObserver> observers;

    //parameterised constructor
    public ParkingFloor(int floorNumber)
    {
        this.floorNumber = floorNumber;

        this.parkingSpots = new ArrayList<>();

        this.observers = new ArrayList<>();
    }

    public int getFloorNumber()
    {
        return this.floorNumber;
    }

    public void addParkingSpot(ParkingSpot spot)
    {
        parkingSpots.add(spot);
    }

    public void addObserver(ParkingObserver observer)
    {
        observers.add(observer);
    }

    private void notifyObservers()
    {
        for(ParkingObserver observer : observers)
        {
            observer.update();
        }
    }

    //Method is going to search parking spot for specific vehicle
    public ParkingSpot findAvailableSpot(Vehicle vehicle )
    {
        for(ParkingSpot spot : parkingSpots)
        {
            if(!spot.isOccupied() && spot.canFitVehicle(vehicle))
            {
                return spot;
            }
        }

        return null;
    }

    //called when new vehicle gets parked
    public void occupySpot(ParkingSpot spot, Vehicle vehicle)
    {
        //allocate spot for vehicle
        spot.parkVehicle(vehicle);

        //notify all observers about the availability of spots
        notifyObservers();

    }

    //called when vehicle parkingspot gets released
    public void releaseSpot(ParkingSpot spot)
    {
        //release the already allocated spot
        spot.removeVehicle();

        //notify all observers about the availability of spots
        notifyObservers();

    }

    //It is used to get available count of vehicle
    public int getAvailableCount(SpotType type)
    {
        int count = 0;

        for(ParkingSpot spot : parkingSpots)
        {
            if(spot.getSpotType() == type && !spot.isOccupied())
            {
                count++;
            }
        }

        return count;
    }

    //Display all parking spots on specific floors 
    public void displayFloor()
    {
        System.out.println();

        System.out.println("Floor : "+floorNumber);

        for(ParkingSpot spot : parkingSpots)
        {
            spot.display();
        }
    }

}

////////////////////////////////////////////////////////////////////
// Step 7 : Create ParkingDisplayBoard class
// It is used to create a class which displays the parking status .

// Subject -> ParkingFloor
// Observer -> ParkingDisplayBoard

// Note : Any observer is going to observe the subject.
//        There will be multiple observers for one subject 

// Concepts : Pbserver Design Pattern
////////////////////////////////////////////////////////////////////

class ParkingDisplayBoard implements ParkingObserver
{
    //Floor whose availability is displayed by this board
    private ParkingFloor floor;

    public ParkingDisplayBoard(ParkingFloor floor)
    {
        this.floor = floor;
    }

    //automatically called whenever floor availability changes
    @Override 
    public void update()
    {
        System.out.println();
        System.out.println("------------Display Board----------");

        System.out.println("Floor : "+floor.getFloorNumber());
        System.out.println("Available Bike Spots : "+floor.getAvailableCount(SpotType.BIKE));
        System.out.println("Available Car Spots : "+floor.getAvailableCount(SpotType.CAR));
        System.out.println("Available Truck Spots : "+floor.getAvailableCount(SpotType.TRUCK));

        System.out.println("-----------------------------------");
        System.out.println();
    }
}

//we can create new observers for same subject
/*
    class ParkingWebsite implements ParkingObserver
    {
        public void update()
        {
        
        }
    }
*/

////////////////////////////////////////////////////////////////////
// Step 8 : Create ParkingStrategy class
// It is used to create a class which is responsible to decide the 
// Parking spot selection.
// Concepts : Strategy Design Pattern
////////////////////////////////////////////////////////////////////

//Defines a comman concepts for parking spot selction algorithm
interface ParkingStrategy
{
    ParkingSpot findSpot(List<ParkingFloor> floors,Vehicle vehicle);
}

//Selects the first available parking spot
class FirstAvailableParkingStrategy implements ParkingStrategy
{
    @Override 
    public ParkingSpot findSpot(List<ParkingFloor> floors,Vehicle vehicle)
    {
        //Iterate over all available floors 
        for(ParkingFloor floor : floors)
        {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);

            if(spot != null)
            {
                return spot;
            }
        }

        return null;
    }
}

/* 
    class FirstAvailableParkingStrategy implements ParkingStrategy
    {

    } 
*/

////////////////////////////////////////////////////////////////////
// Step 9 : Create PricingStrategy class
// It is used to create a class Pricing Strategy
// It keeps the pricing algorithm independent of exit logic 
// Concepts : Strategy Design Pattern
////////////////////////////////////////////////////////////////////

interface PricingStrategy
{
    double calculatePrice(Vehicle vehicle, long hours);
}

class NormalPricingStrategy implements PricingStrategy
{
    @Override 
    public double calculatePrice(Vehicle vehicle, long hours)
    {
        if(hours <= 0)
        {
            hours = 1;
        }

        switch(vehicle.getVehicleType())
        {
            case BIKE:
                return hours*20;

            case CAR:
                return hours*50;

            case TRUCK:
                return hours*100;

            default:
                return 0; 

        }
    }
}

class WeekendPricingStrategy implements PricingStrategy
{
    @Override 
    public double calculatePrice(Vehicle vehicle, long hours)
    {
        if(hours <= 0)
        {
            hours = 1;
        }

        switch(vehicle.getVehicleType())
        {
            case BIKE:
                return hours*40;

            case CAR:
                return hours*100;

            case TRUCK:
                return hours*200;

            default:
                return 0; 

        }
    }
}

////////////////////////////////////////////////////////////////////
// Step 10 : Create PaymentStrategy class
// It is used to create a class Payment Strategy
// It supports different types of payment methods 
// Concepts : Strategy Design Pattern
////////////////////////////////////////////////////////////////////

//comman contract for all payment methods
interface PaymentStrategy
{
    void pay(double amount);
}

class UPIPayment implements PaymentStrategy
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("UPI Payment successful : Rs. "+amount);
    }
}

class CardPayment implements PaymentStrategy
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("Card Payment successful : Rs. "+amount);
    }
}

class CashPayment implements PaymentStrategy
{
    @Override 
    public void pay(double amount)
    {
        System.out.println("Cash Payment successful : Rs. "+amount);
    }
}

////////////////////////////////////////////////////////////////////
// Step 11 : Create ParkingTicket class
// It is used to represent one complete parking transactions 
////////////////////////////////////////////////////////////////////

class ParkingTicket
{
    //Used for generating unique tickets 
    private static int counter = 1000;

    //Ticket number for unique ticket
    private int ticketNumber;

    //vehicle associated with taht ticket
    private Vehicle vehicle;

    //Floor on which vehicle is parked
    private ParkingFloor floor;

    //Actual spot on which the vehicle is parked
    private ParkingSpot spot;

    //Time at which vehicle arrives
    private LocalDateTime entryTime;

    //Time at which vehicle exited from parkingfloor
    private LocalDateTime exitTime;

    //It maintains the status of ticket
    private TicketStatus status;

    public ParkingTicket(
                            Vehicle vehicle,
                            ParkingFloor floor,
                            ParkingSpot spot
                        )
    {
        this.ticketNumber = ++counter;
        this.vehicle = vehicle;
        this.floor = floor;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    //Getter method for ticketNumber
    public int getTicketNumber()
    {
        return this.ticketNumber;
    }

    //Getter method for vehicle
    public Vehicle getVehicle()
    {
        return this.vehicle;
    }

    //Getter method for floor
    public ParkingFloor getFloor()
    {
        return this.floor;
    }

    //Getter method for spot
    public ParkingSpot getSpot()
    {
        return this.spot;
    }

    //Getter method for entryTime
    public LocalDateTime getEntryTime()
    {
        return this.entryTime;
    }

    //Getter method for exitTime
    public LocalDateTime getExitTime()
    {
        return this.exitTime;
    }

    //Getter method for status
    public TicketStatus getStatus()
    {
        return this.status;
    }

    //Method gets called when vehicle is going out
    public void closeTicket()
    {
        this.exitTime = LocalDateTime.now();
        this.status = TicketStatus.CLOSED;
    }

    //Calculate the total no.of hours vehicle is parked
    public long calculateHours()
    {
        LocalDateTime endTime;

        if(exitTime == null)
        {
            endTime = LocalDateTime.now();
        }
        else 
        {
            endTime = exitTime;
        }

        //Calcualtes the actual time
        long minutes = Duration.between(entryTime, endTime).toMinutes();

        //Convert minutes to Hours
        long hours = minutes / 60;

        if(minutes % 60 != 0)
        {
            hours++;
        }

        if(hours == 0)
        {
            hours = 1;
        }

        return hours;
    }

    //It will display complete ticket on screen
    public void displayTicket()
    {
        System.out.println();

        System.out.println("-----------------------------------");
        System.out.println("-------- Parking Ticket -----------");
        System.out.println("-----------------------------------");

        System.out.println("Ticket Number : "+this.ticketNumber);
        System.out.println("Vehicle Number : "+this.vehicle.getVehicleNumber());
        System.out.println("Vehicle Type : "+this.vehicle.getVehicleType());
        System.out.println("Floor Number : "+this.floor.getFloorNumber());
        System.out.println("Spot Number : "+this.spot.getSpotNumber());
        System.out.println("Entry Time : "+this.entryTime);
        System.out.println("Ticket Status : "+this.status);

        System.out.println("-----------------------------------");
        
        System.out.println();
    }

}

////////////////////////////////////////////////////////////////////
// Step 12 : Create EntryGate class
// Itis used to handle entry of a vehicle and its tickets generation 
////////////////////////////////////////////////////////////////////

class EntryGate
{
    private int gateNumber;

    public EntryGate(int gateNumber)
    {
        this.gateNumber = gateNumber;
    }

    public int getGateNumber()
    {
        return  this.gateNumber;
    }

    //it generate new parking ticket when vehicle enters
    public ParkingTicket generateTicket(Vehicle vehicle, ParkingFloor floor, ParkingSpot spot)
    {
        System.out.println("vehicle entering from gate : "+this.gateNumber);

        return new ParkingTicket(vehicle,floor,spot);
    }


}

////////////////////////////////////////////////////////////////////
// Step 13 : Create ExitGate class
// It is used to handle billing and payment during the vehicle exit  
////////////////////////////////////////////////////////////////////

class ExitGate
{
    private int gateNumber;

    public ExitGate(int gateNumber)
    {
        this.gateNumber = gateNumber;
    }

    public int getGateNumber()
    {
        return this.gateNumber;
    }

    //This performs complete exit operations
    public void processExit(
                                ParkingTicket parkingTicket,
                                PricingStrategy pricingStrategy,
                                PaymentStrategy paymentStrategy
                            )
    {
        //Step 1 : close ticket and record exit time
        parkingTicket.closeTicket();                          //$$$$$$$$$$$

        //Step 2: calcualte the parking duration
        long hours = parkingTicket.calculateHours();

        //Step 3 : calculate parkingcharges
        double amount = pricingStrategy.calculatePrice(parkingTicket.getVehicle(), hours);

        System.out.println();

        System.out.println("Vehicle exiting from gate : "+gateNumber);

        System.out.println("Parking duration : "+hours);

        System.out.println("Parking charges : "+amount);

        System.out.println();

        //Step 4 : process the payment using  payment strategy

        paymentStrategy.pay(amount);
        
    }
}

////////////////////////////////////////////////////////////////////
// Step 14 : Create ParkingLot class
// Pattern : Singleton Pattern
// This class is the main controller of complete parking system 
////////////////////////////////////////////////////////////////////

class ParkingLot
{
    //instance of class
    private static ParkingLot instance;

    //Store the parking lot name
    private String parkingLotName;

    //Stores all floors of the parking lot
    private List<ParkingFloor> floors;

    //Maps the ticket number with active parking slot
    private Map<Integer, ParkingTicket> activeTickets;

    //Maps vehicle number with active tickets
    //Use for searching vehicle
    //It prevents duplicate parking
    private  Map<String,ParkingTicket> vehicleTicketMap;

    //Algorithm used for selecting parking spot
    private ParkingStrategy parkingStrategy;

    //Algorithm used for calculating parking charges
    private PricingStrategy pricingStrategy;

    //Private constructor for Singleton class

    private ParkingLot()
    {
        floors = new ArrayList<>();

        activeTickets = new HashMap<>();

        vehicleTicketMap = new HashMap<>();

        //Default parking strategy
        parkingStrategy = new FirstAvailableParkingStrategy();

        //Default pricing startegy
        pricingStrategy = new NormalPricingStrategy();
    }

    //Method to return singleton class object
    public static synchronized ParkingLot getInstance()
    {
        if(instance == null)
        {
            instance = new ParkingLot();
        }

        return instance;
    }

    //use to set name for complete parking lot 
    public void setParkingLotName(String parkingLotName)
    {
        this.parkingLotName = parkingLotName;
    }

    //used to add new parking floor
    public void addFloor(ParkingFloor floor)
    {
        //Insert floors in ArrayList
        floors.add(floor);
    }

    //This method returns list of all floors
    public List<ParkingFloor> getFloors()
    {
        return floors;
    }
    
    //This method can be used to change the default parking strategy
    public void setParkingStrategy(ParkingStrategy strategy)
    {
        this.parkingStrategy = strategy;
    }

    //This method can be used to change the default pricing strategy
    public void setPricingStrategy(PricingStrategy strategy)
    {
        this.pricingStrategy = strategy;
    } 

    /*
        Algorithm for parking the vehicle
                 |
        check duplicate vehicle
        Fnd availabel spot
        Identify floor
        Occupy spot for vehicle 
        Generate ticket for vehicle
        store the final ticket

    */
    public ParkingTicket parkVehicle(Vehicle vehicle, EntryGate entryGate)
    {
        //Step 1 : Prevent the same vehicle for being parked multiple times
        if(vehicleTicketMap.containsKey(vehicle.getVehicleNumber()))
        {
            System.out.println("This vehicle is already parked");

            throw new RuntimeException("This vehicle is already parked");
        } 

        //Step 2 : Find the available parking spot
        ParkingSpot spot = parkingStrategy.findSpot(floors, vehicle);

        //if there is no empty spot
        if(spot == null)
        {
            throw new RuntimeException("Parking is full");
        }

        //Step 3 : Identify the exact floor for vehicle
        ParkingFloor selectedFloor = null;

        for(ParkingFloor floor : floors)
        {
            ParkingSpot temp = floor.findAvailableSpot(vehicle);

            if(temp == spot)
            {
                selectedFloor = floor;
                break;
            }

        }

        if(selectedFloor == null)
        {
            throw new RuntimeException("Unable to identify floor");
        }

        //Step 4 : Occupy the spot
        selectedFloor.occupySpot(spot, vehicle);

        //Step 5 : Generate Parking Ticket from entry gate
        ParkingTicket ticket = entryGate.generateTicket(vehicle, selectedFloor, spot);

        //Step 6 : Store ticket using ticket number
        activeTickets.put(ticket.getTicketNumber(),ticket);

        //Step 7 : Store ticket using vehicle number
        vehicleTicketMap.put(vehicle.getVehicleNumber(), ticket);

        return ticket;
    }

    /*
        Find ticket
        process Exit
        Calculate charges
        Payment 
        release spot
        Remove active records
    */
    public void removeVehicle(int ticketNumber, ExitGate exitGate,PaymentStrategy paymentStrategy)
    {
        //Step 1 : Find active ticket using ticket number
        ParkingTicket ticket = activeTickets.get(ticketNumber);

        if(ticket == null)
        {
            throw new RuntimeException("There is no such ticket");
        }

        //Step 2 : Perform billing and payment
        exitGate.processExit(ticket, pricingStrategy, paymentStrategy);

        //Step 3 : Release the occupied spot
        ticket.getFloor().releaseSpot(ticket.getSpot());

        //Step 4 : Remove ticket
        activeTickets.remove(ticketNumber);

        //Step 5 : Remove vehicle from actice vehicle
        vehicleTicketMap.remove(ticket.getVehicle().getVehicleNumber());

        System.out.println("Vehicle removed successfully");

    }

    //Search the specified vehicle
    public ParkingTicket searchVehicle(String vehicleNumber)
    {
        return vehicleTicketMap.get(vehicleNumber);
    }

    //Display complete Parking Lot information
    public void displayParkingLot()
    {
        System.out.println();
        System.out.println("----------------------------------------------");
        System.out.println("--------------Parking Lot Details-------------");
        System.out.println("----------------------------------------------");

        for(ParkingFloor floor : floors)
        {
            floor.displayFloor();
        }
    }

}//End of ParkingLot class


////////////////////////////////////////////////////////////////////
// Step 15 : Controller of the Project
////////////////////////////////////////////////////////////////////

/*
    1 : Create ParkingLot class object
    2 : Create floors
    3 : Add Parking spots
    4 : Create Display board
    5 : Register observer
    6 : Add floor to parking lot
    7 : Create Entry Exit Gates
    8 : Display Menu
*/

class program1017
{
    public static void main(String A[]) throws Exception
    {
        Scanner sobj = new Scanner(System.in);

        ///////////////////////////////////////////////////////
        /// 
        /// 1 : Create SingleLot Parking Object
        /// 
        ///////////////////////////////////////////////////////
        
        ParkingLot parkingLot = ParkingLot.getInstance();

        parkingLot.setParkingLotName("ParkEngine");

        ///////////////////////////////////////////////////////
        /// 
        /// 2 : Create Multiple Floors 
        /// 
        ///////////////////////////////////////////////////////

        //Add First Floor 
        ParkingFloor floor1 = new ParkingFloor(1);


        ///////////////////////////////////////////////////////
        /// 
        /// 3 : Create Multiple Spots 
        /// 
        ///////////////////////////////////////////////////////

        floor1.addParkingSpot(new BikeSpot(101));
        floor1.addParkingSpot(new BikeSpot(102));

        floor1.addParkingSpot(new CarSpot(103));
        floor1.addParkingSpot(new CarSpot(104));

        floor1.addParkingSpot(new TruckSpot(105));
        floor1.addParkingSpot(new TruckSpot(106));

        ///////////////////////////////////////////////////////
        /// 
        /// 4 : Create Display Board 
        /// 
        ///////////////////////////////////////////////////////
        
        ParkingDisplayBoard board1 = new ParkingDisplayBoard(floor1);

        //Register the display board with observer
        floor1.addObserver(board1);


        //Add Second Floor
        ParkingFloor floor2 = new ParkingFloor(2);


        ///////////////////////////////////////////////////////
        /// 
        /// 3 : Create Multiple Spots 
        /// 
        ///////////////////////////////////////////////////////

        floor2.addParkingSpot(new BikeSpot(201));
        floor2.addParkingSpot(new BikeSpot(202));

        floor2.addParkingSpot(new CarSpot(203));
        floor2.addParkingSpot(new CarSpot(204));

        floor2.addParkingSpot(new TruckSpot(205));
        floor2.addParkingSpot(new TruckSpot(206));

        ///////////////////////////////////////////////////////
        /// 
        /// 4 : Create Display Board 
        /// 
        ///////////////////////////////////////////////////////
        
        ParkingDisplayBoard board2 = new ParkingDisplayBoard(floor2);

        //Register the display board with observer
        floor2.addObserver(board2);

        ///////////////////////////////////////////////////////
        /// 
        /// 6 : Add floors to parking Lot
        /// 
        ///////////////////////////////////////////////////////
        
        parkingLot.addFloor(floor1);
        parkingLot.addFloor(floor2);

        ///////////////////////////////////////////////////////
        /// 
        /// 7 : Create Entry and Exit gate 
        /// 
        ///////////////////////////////////////////////////////

        EntryGate entryGate = new EntryGate(1);

        ExitGate exitGate = new ExitGate(1);
        
        ///////////////////////////////////////////////////////
        /// 
        /// 8 : Create Display Menu 
        /// 
        ///////////////////////////////////////////////////////
        
        int choice = 0;

        while(true)
        {
            System.out.println("----------------------------------------------");
            System.out.println("--------------- ParkEngine -------------------");
            System.out.println("----------------------------------------------");

            System.out.println("1 : Park Vehicle");
            System.out.println("2 : Exit Vehicle");
            System.out.println("3 : Search Vehicle");
            System.out.println("4 : Display ParkingLot");
            System.out.println("5 : Exit");

            System.out.println("Enter your choice : ");

            choice = sobj.nextInt();

            try 
            {
                switch(choice)
                {
                    case 1: //Park Vehicle
                    {
                        System.out.println();

                        System.out.println("Select vehicle type ");

                        System.out.println("1 : Bike");
                        System.out.println("2 : Car");
                        System.out.println("3 : Truck");

                        int type = sobj.nextInt();

                        System.out.println("Enter vehicle number : ");

                        String number = sobj.next();

                        Vehicle vehicle;

                        //Factory pattern is used

                        switch(type)
                        {
                            case 1: //Bike
                                vehicle = VehicleFactory.createVehicle(VehicleType.BIKE, number);
                                break;

                            case 2: //Car
                                vehicle = VehicleFactory.createVehicle(VehicleType.CAR, number);
                                break;

                            case 3: //Truck
                                vehicle = VehicleFactory.createVehicle(VehicleType.TRUCK, number);
                                break;

                            default:
                                System.out.println("Invalid type of vehicle");
                                continue;
                        }

                        //park the vehicle and genearte ticket
                        ParkingTicket ticket = parkingLot.parkVehicle(vehicle, entryGate);

                        //Display generted ticket
                        ticket.displayTicket();

                        break;

                    } //End of case1

                    case 2: //Exit vehicle
                    {
                        System.out.println("Enter ticket number : ");

                        int ticketNumber = sobj.nextInt();

                        System.out.println();

                        System.out.println("Enter the payment option : ");

                        System.out.println("1 : Cash");
                        System.out.println("2 : UPI");
                        System.out.println("3 : Card");

                        int paymentType  = sobj.nextInt();

                        PaymentStrategy paymentStrategy;

                        switch(paymentType)
                        {
                            case 1: //Cash
                                paymentStrategy = new CashPayment();
                                break;

                                case 2: //UPI
                                paymentStrategy = new UPIPayment();
                                break;

                                case 3: //Card
                                paymentStrategy = new CardPayment();
                                break;

                                default:
                                    System.out.println("Invalid option");
                                    continue;

                        } //End of paymenttype switch

                        parkingLot.removeVehicle(ticketNumber, exitGate, paymentStrategy);
                        break;

                    }

                    case 3: //Search Vehicle
                    {
                        System.out.println("Enter vehicle number : ");

                        String vehiclenumber = sobj.next();

                        ParkingTicket ticket = parkingLot.searchVehicle(vehiclenumber);

                        if(ticket == null)
                        {
                            System.out.println("This Vehicle is not parked");
                        }
                        else 
                        {
                            ticket.displayTicket();
                        }

                        break;
                    }

                    case 4: //Display Parking Lot
                    {
                        parkingLot.displayParkingLot();

                        break;

                    }

                    case 5:
                    {
                        System.out.println("Thank you for using ParkEngine");

                        sobj.close();

                        return;
                    }

                    default:
                    {
                        System.out.println("Invalid option");
                    }

                }//End of switch

            }//End of try block
            catch(Exception e)
            {
                System.out.println("Exception occured : "+e);
            }

        }//End of while

    }//End of main class



} //End of  class