/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.it2023077;

import java.util.*;
//11,13

/**
 *
 * @author tsaou
 */
public class It2023077 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        
        // Initialize ArrayLists for different entities
        ArrayList<Product> products = new ArrayList();     
        ArrayList<Driver> drivers = new ArrayList();
        ArrayList<Lockers> lockers = new ArrayList();
        ArrayList<Customer> customers = new ArrayList();
        ArrayList<Order> orders = new ArrayList();
        ArrayList<Review> reviews = new ArrayList();
        
        // Initialize IDs for entities
        int lockerID = 0;
        int productID = 0;
        int driverID = 0;
        int customerID = 0;
        int orderID = 0;
        int reviewsID = 0;
        
        //Create product objects and add them to the list
        products.add(new Product(++productID,"001", "iPhone 15", "Smartphone", "Apple"));
        products.add(new Product(++productID,"002", "Samsung S24", "Smartphone", "Samsung"));
        products.add(new Product(++productID,"003", "Apple Watch Series 9 ", "Smartwatch", "Apple"));
        products.add(new Product(++productID,"004", "Razer BlackShark V2 Pro", "Gaming Headsets", "Razer"));
        products.add(new Product(++productID,"005", "MSI Katana 17", "Gaming Laptop", "MSI"));
        products.add(new Product(++productID,"006", "iPhone 15 pro max", "Smartphone", "Apple"));
        products.add(new Product(++productID,"007", "Huawei Watch Fit 3", "Smartwatch", "Huawei"));
        products.add(new Product(++productID,"008", "Razer Baraccuda Pro ", "Gaming Headsets", "Razer"));
        products.add(new Product(++productID,"009", "Air Pods pro 2", "Bluethooth Handsfree", "Apple"));
        products.add(new Product(++productID,"010", "Samsung smart TV", "TV", "Samsung"));
        
        //Create customer objects and add them to the list
        customers.add(new Customer(++customerID,"John", "Doe", "123 Main St", "john.doe@gmail.com"));
        customers.add(new Customer(++customerID,"Jane", "Smith", "456 Elm St", "jane.smith@gmail.com"));
        customers.add(new Customer(++customerID,"Alice", "Johnson", "789 Maple St", "alice.johnson@gmail.com"));
        customers.add(new Customer(++customerID,"Bob", "Williams", "101 Oak St", "bob.williams@gmail.com"));
        customers.add(new Customer(++customerID,"Carol", "Brown", "202 Pine St", "carol.brown@gmail.com"));
        customers.add(new Customer(++customerID,"David", "Jones", "303 Cedar St", "david.jones@gmail.com"));
        customers.add(new Customer(++customerID,"Eve", "Davis", "404 Birch St", "eve.davis@gmail.com"));
        customers.add(new Customer(++customerID,"Frank", "Miller", "505 Spruce St", "frank.miller@gmail.com"));
        customers.add(new Customer(++customerID,"Grace", "Wilson", "606 Fir St", "grace.wilson@gmail.com"));
        customers.add(new Customer(++customerID,"Hank", "Moore", "707 Aspen St", "hank.moore@gmail.com"));
        
        //Create driver objects and add them to the list
        drivers.add(new Driver(++driverID,"Tom", "Garcia", "111 Palm St", "tom.garcia@gmail.com", "111111111", "AB1234", true, false));
        drivers.add(new Driver(++driverID,"Sara", "Martinez", "222 Birch St", "sara.martinez@gmail.com", "222222222", "CD5678", true, false));
        drivers.add(new Driver(++driverID,"Paul", "Rodriguez", "333 Oak St", "paul.rodriguez@gmail.com", "333333333", "EF9012", false, true));
        drivers.add(new Driver(++driverID,"Lucy", "Hernandez", "444 Pine St", "lucy.hernandez@gmail.com", "444444444", "GH3456", false, true));
        drivers.add(new Driver(++driverID,"Mike", "Lopez", "555 Oak St", "mike.lopez@gmail.com", "555555555", "IJ7890", true, false));
        drivers.add(new Driver(++driverID,"Nancy", "Gonzalez", "666 Birch St", "nancy.gonzalez@gmail.com", "666666666", "KL1234", false, true));
        drivers.add(new Driver(++driverID,"Sam", "Wilson", "777 Palm St", "sam.wilson@gmail.com", "777777777", "MN5678", true, false));
        drivers.add(new Driver(++driverID,"Olivia", "Anderson", "888 Maple St", "olivia.anderson@gmail.com", "888888888", "OP9012", true, false));
        drivers.add(new Driver(++driverID,"Rick", "Thomas", "999 Pine St", "rick.thomas@gmail.com", "999999999", "QR3456", false, true));
        drivers.add(new Driver(++driverID,"Emma", "Taylor", "1010 Palm St", "emma.taylor@gmail.com", "101010101", "ST7890", false, true));
        
        //Create locker objects and add them to the list
        lockers.add(new Lockers(++lockerID,"Palm St", 10));
        lockers.add(new Lockers(++lockerID,"Eim St", 15));
        lockers.add(new Lockers(++lockerID,"Pine St", 10));
        lockers.add(new Lockers(++lockerID,"Maple St", 5));
        lockers.add(new Lockers(++lockerID,"Birch St", 5));
        
        
        //Create order objects and add them to the list
        orders.add(new Order(++orderID, customers.get(0), "02-05-2024",  new Product[]{products.get(0), products.get(8)}, new int[]{1, 1}, "123 Main St", null, false, drivers.get(2)));
        orders.add(new Order(++orderID, customers.get(1), "10-05-2024",  new Product[]{products.get(1)}, new int[]{2}, "456 Eim St", lockers.get(1), true, drivers.get(0)));
        lockers.get(1).getAvailableLocker();
        orders.add(new Order(++orderID, customers.get(2), "13-05-2024",  new Product[]{products.get(2), products.get(6)}, new int[]{10, 5}, "789 Maple St", lockers.get(3), false, drivers.get(1)));
        lockers.get(2).getAvailableLocker();
        orders.add(new Order(++orderID, customers.get(3), "20-05-2024",  new Product[]{products.get(3), products.get(4)}, new int[]{1, 1}, "101 Oak St", null, true, drivers.get(2)));
        orders.add(new Order(++orderID, customers.get(4), "25-05-2024",  new Product[]{products.get(9)}, new int[]{1}, "202 Pine Stt", null, false, drivers.get(3)));
        orders.add(new Order(++orderID, customers.get(5), "02-06-2024",  new Product[]{products.get(5), products.get(0)}, new int[]{20, 15}, "303 Cedar St", null, false, drivers.get(5)));
        orders.add(new Order(++orderID, customers.get(6), "05-06-2024",  new Product[]{products.get(3), products.get(7)}, new int[]{5, 5}, "404 Birch St", lockers.get(4), false, drivers.get(6)));
        lockers.get(4).getAvailableLocker();
        orders.add(new Order(++orderID, customers.get(7), "09-06-2024",  new Product[]{products.get(1)}, new int[]{1}, "1505 Spruce St", null, true, drivers.get(8)));
        
        //Create review objects and add them to the list
        reviews.add(new Review(++reviewsID,9,customers.get(1)));
        reviews.add(new Review(++reviewsID,7,customers.get(3)));
        
                                      
                                      
        
        
        // Main menu loop
        while(true){
            System.out.println("   MAIN MENU");
            System.out.println("1. Administrator menu");
            System.out.println("2. Customer menu");
            System.out.println("3. Exit");
            
            // Validate user input for main menu choice
            int choice1 = 0;
            boolean validchoice = false;
            while(!validchoice){
                if(scanner.hasNextInt()){
                    choice1 = scanner.nextInt();
                    scanner.nextLine();// Consume newline left by nextInt
                    validchoice = true;
                }else {
                    //Wrong input print message
                    System.out.println("That's not a valid input. Please try again.");
                    scanner.next(); // Clear the invalid input
                }
            }    
            switch(choice1){         
        
                case 1:
                    // Administrator menu loop
                    while(true){
                        //Administrator's menu choices
                        System.out.println("Choose mode: ");
                        System.out.println("1. Add a product.");
                        System.out.println("2. Display all products.");
                        System.out.println("3. Add a driver.");
                        System.out.println("4. Display all drivers.");
                        System.out.println("5. Add a locker.");
                        System.out.println("6. Display all lockers.");
                        System.out.println("7. Add a customer.");
                        System.out.println("8. Display all customers.");
                        System.out.println("9. Make an order.");
                        System.out.println("10. Change the driver.");
                        System.out.println("11. Update the order status and the locker availability.");
                        System.out.println("12. Search an order and display the order details.");
                        System.out.println("13. Display the total number of orders and the total quantity per barcode or product category.");
                        System.out.println("14. Display the total number of orders per driver, and the total number of orders that went to lockers and at the customer's place.");
                        System.out.println("15. Diplay the average rating of the delivery service as well as the largest and smallest rating from the customers.");
                        System.out.println("16. Exit");

                        // Validate user input for administrator menu choice
                        int choice2 = 0;
                        boolean validchoice2 = false;
                        while(!validchoice2){
                            if(scanner.hasNextInt()){
                                choice2 = scanner.nextInt();
                                scanner.nextLine();
                                //Correct input
                                validchoice2 = true;
                            }else {
                                System.out.println("That's not a valid input. Please try again.");
                                scanner.next(); // Clear the invalid input
                            }
                        }    

                        switch(choice2){
                                case 1:
                                    //Add a product
                                    String barcode = "";
                                    boolean uniqueBarcode = false;
                                    while (!uniqueBarcode) {
                                        System.out.println("Enter Barcode: ");
                                        barcode = scanner.nextLine();
                                        uniqueBarcode = true;
                                        for (Product product : products) {
                                            if (product.getBarcode().equals(barcode)) {
                                                uniqueBarcode = false;
                                                System.out.println("Barcode already exists. Please enter a unique barcode.");
                                                break;
                                            }
                                        }
                                    }

                                    System.out.println("Enter Name");
                                    String name = scanner.nextLine();
                                    System.out.println("Enter Category");
                                    String category = scanner.nextLine();
                                    System.out.println("Enter Brand");
                                    String brand = scanner.nextLine();
                                    //Add the new product to the list
                                    products.add(new Product(++productID,barcode,name,category,brand));
                                    System.out.println("Product added successfully");
                                    break;

                                case 2:
                                    //Display all products
                                    for (Product product: products){
                                        System.out.println(product.toString());
                                        System.out.println();
                                    }
                                    break;
                                case 3:
                                    //Add a driver
                                    boolean validInput = false;
                                    boolean DeliversToLockers = false;
                                    boolean DeliversToHome = false;
                                    System.out.println("Enter driver's firstname");
                                    String driverFirstName = scanner.nextLine();
                                    System.out.println("Enter driver's last name");
                                    String driverLastName = scanner.nextLine();
                                    System.out.println("Enter driver's adress");
                                    String driverAddress = scanner.nextLine();
                                    System.out.println("Enter driver's email");
                                    String driverEmail = scanner.nextLine();
                                    System.out.println("Enter driver's tax number");
                                    String TaxNumber = scanner.nextLine();
                                    System.out.println("Enter driver's vehicle plate");
                                    String VehiclePlate = scanner.nextLine();
                                    
                                    // Validate and set boolean values for delivery at lockers
                                    while (!validInput) {
                                        System.out.println("Does the driver deliver the order at the lockers?(True/False)");
                                        if (scanner.hasNextBoolean()) {
                                            DeliversToLockers = scanner.nextBoolean();
                                            validInput = true;
                                        } else {
                                            System.out.println("That's not a valid boolean value. Please enter either 'true' or 'false'.");
                                            scanner.next(); // Clear the invalid input
                                        }
                                    }
                                    
                                    // Validate and set boolean values for delivery at the customer's place
                                    validInput = false;
                                    while (!validInput) {
                                        System.out.println("Does the driver deliver the order at the customer's place?(True/False)");
                                        if (scanner.hasNextBoolean()) {
                                            DeliversToHome = scanner.nextBoolean();
                                            validInput = true;
                                        } else {
                                            System.out.println("That's not a valid boolean value. Please enter either 'true' or 'false'.");
                                            scanner.next(); // Clear the invalid input
                                        }
                                    }
                                    
                                    //Add the new driver to the list
                                    drivers.add(new Driver(++driverID,driverFirstName,driverLastName,driverAddress,driverEmail,TaxNumber,VehiclePlate,DeliversToLockers,DeliversToHome));
                                    System.out.println("Driver added successfully");
                                    break;
                                    

                                case 4:
                                    //Display all the drivers
                                    for (Driver driver: drivers){
                                        System.out.println(driver.toString());
                                        System.out.println();
                                    }
                                    break;

                                case 5:
                                    //Add a locker
                                    boolean isValid1 = false;
                                    int totalLockers = 0;
                                    System.out.println("Enter locker's adress");
                                    String LockerAddress = scanner.nextLine();
                                    
                                    // Validate user input for the number of the lockers
                                    while(!isValid1){
                                        System.out.println("Enter the number of lockers");
                                        if (scanner.hasNextInt()) {
                                            totalLockers = scanner.nextInt();  
                                            scanner.nextLine();
                                            isValid1 = true;
                                        } else {
                                            System.out.println("That's not a valid input. Please try again.");
                                            scanner.next(); // Clear the invalid input
                                        }
                                    }
                                    
                                    //Add the new locker to the list
                                    lockers.add(new Lockers(++lockerID,LockerAddress,totalLockers));
                                    System.out.println("Locker added successfully");
                                    break;
                                    
                                case 6:
                                    //Display all the lockers
                                    for (Lockers locker: lockers){
                                        System.out.println(locker.toString());
                                        System.out.println();
                                    }
                                    break;

                                case 7:
                                    //Add a customer
                                    System.out.println("Enter customer's first name");
                                    String CustFirstName = scanner.nextLine();
                                    System.out.println("Enter customer's last name");
                                    String CustLastName = scanner.nextLine();
                                    System.out.println("Enter customer's adress");
                                    String CustAddress = scanner.nextLine();
                                    System.out.println("Enter customer's email");
                                    String CustEmail = scanner.nextLine();
                                    
                                    //Add the new customer to the list
                                    customers.add(new Customer(++customerID,CustFirstName,CustLastName,CustAddress,CustEmail));
                                    System.out.println("Customer added successfully");
                                    break;

                                case 8:
                                    //Display all the customers
                                    for(Customer customer: customers){
                                        System.out.println(customer.toString());
                                        System.out.println();
                                    }
                                    break;

                                case 9:
                                    //Make order
                                    boolean flagLocker = false;
                                    int lockersNumber = 0;
                                    
                                    //Check if there are available products
                                    if(products.size() > 0){
                                        
                                        //Check if the customer is old or new from his name
                                        Customer custOrder = new Customer();
                                        boolean flagFindCust = false;
                                        System.out.println("Enter customer's first name");
                                        String orderCustFirstName = scanner.nextLine();
                                        System.out.println("Enter customer's last name");
                                        String orderCustLastName = scanner.nextLine();
                                        for(Customer customer: customers){                  
                                            if (customer.getCustFirstName().equals(orderCustFirstName) && customer.getCustLastName().equals(orderCustLastName)){
                                                //Found the customer
                                                custOrder = customer;
                                                flagFindCust = true;
                                                System.err.println("The customer already exists in the system");
                                                break;
                                            }
                                        }
                                       
                                        //Create new customer
                                        if (flagFindCust == false){
                                            System.out.println("Enter customer's adress");
                                            String orderCustAddress = scanner.nextLine();
                                            System.out.println("Enter customer's email");
                                            String orderCustEmail = scanner.nextLine();
                                            
                                            //Add the new customer to the customer's list
                                            custOrder = new Customer(++customerID,orderCustFirstName,orderCustLastName,orderCustAddress,orderCustEmail);
                                            customers.add(custOrder);
                                        }
                                        
                                        //Find or create new driver
                                        Driver driverOrder = new Driver();
                                        boolean flagFindDriver = false;
                                        System.out.println("Enter driver's firstname");
                                        String orderDriverFirstName = scanner.nextLine();
                                        System.out.println("Enter driver's last name");
                                        String orderDriverLastName = scanner.nextLine();
                                        for(Driver driver: drivers){                  
                                            if (driver.getDriverFirstName().equals(orderDriverFirstName) && driver.getDriverLastName().equals(orderDriverLastName)){
                                                //Found the driver
                                                driverOrder = driver;
                                                flagFindDriver = true;
                                                System.out.println("The driver already exists in the system");
                                                break;
                                            }
                                        }
                                        
                                        //Create new Driver
                                        if(flagFindDriver == false){
                                            validInput = false;
                                            boolean orderDeliversToLockers = false;
                                            boolean orderDeliversToHome = false;
                                            System.out.println("Enter driver's adress");
                                            String orderDriverAddress = scanner.nextLine();
                                            System.out.println("Enter driver's email");
                                            String orderDriverEmail = scanner.nextLine();
                                            System.out.println("Enter driver's tax number");
                                            String orderTaxNumber = scanner.nextLine();
                                            System.out.println("Enter driver's vehicle plate");
                                            String orderVehiclePlate = scanner.nextLine();
                                            
                                            // Validate user input for the number of the lockers
                                            while (!validInput) {
                                                System.out.println("Does the driver deliver the order at the lockers?(True/False)");
                                                if (scanner.hasNextBoolean()) {
                                                    orderDeliversToLockers = scanner.nextBoolean();
                                                    scanner.nextLine();
                                                    validInput = true;
                                                } else {
                                                    System.out.println("That's not a valid boolean value. Please enter either 'true' or 'false'.");
                                                    scanner.next(); 
                                                }
                                            }
                                            
                                            // Validate user input for the number of the customer's place
                                            validInput = false;
                                            while (!validInput) {
                                                System.out.println("Does the driver deliver the order at the customer's place?(True/False)");
                                                if (scanner.hasNextBoolean()) {
                                                    orderDeliversToHome = scanner.nextBoolean();
                                                    validInput = true;
                                                    scanner.nextLine();
                                                
                                                } else {
                                                    System.out.println("That's not a valid boolean value. Please enter either 'true' or 'false'.");
                                                    scanner.next(); 
                                                }
                                            }
                                            
                                            //Add the new Driver to the driver's list
                                            driverOrder = new Driver(++driverID,orderDriverFirstName,orderDriverLastName,orderDriverAddress,orderDriverEmail,orderTaxNumber,orderVehiclePlate,orderDeliversToLockers,orderDeliversToHome);
                                            drivers.add(driverOrder);
                                        }
                                        
                                        //Set order date-time
                                        System.out.println("Enter a date-time(format:DD-MM-YYYY) ");
                                        String dateTime = scanner.nextLine();
                                        
                                        //Set order delivery details
                                        String orderAddress = "";
                                        boolean isValid = false;
                                        Lockers orderLocker = new Lockers();
                                        while(!isValid){
                                            //Ask the delivery destination of the order
                                            System.out.println("Where will the order be delivered?");
                                            System.out.println("1. At customer's place");
                                            System.out.println("2. At a locker");
                                            int answer = scanner.nextInt();
                                            scanner.nextLine();
                                            
                                            //Delivery to the customer's place option
                                            if(answer == 1){
                                                System.out.println("Enter an address");
                                                orderAddress = scanner.nextLine();
                                                isValid = true;
                                            }
                                            
                                            //Delivery to the lockers option
                                            else if(answer == 2){
                                                lockersNumber = 0;
                                                flagLocker = false;
                                                int i = 1;
                                                
                                                //Find the first empty locker and occupie it
                                                for(Lockers locker: lockers){
                                                    if(locker.getAvailableLocker()){
                                                        orderLocker = locker;
                                                        flagLocker = true;
                                                        lockersNumber = i;
                                                        break;
                                                    }
                                                    i++;
                                                }
                                                
                                                //No available lockers case
                                                if(flagLocker == false){
                                                    System.out.println("Sorry. There are no available lockers.");
                                                    break;
                                                }
                                                isValid = true;
                                            }else{
                                                System.out.println("Wrong input. Try again.");
                                            }
                                        }
                                        
                                        //Display all available products
                                        for (Product product: products){
                                            System.out.println(product.toString());
                                            System.out.println();
                                        }
                                        
                                        //Initialize arrays and variables for order
                                        Product[] productArray = new Product[2];// Max 2 products per order
                                        int[] quantities = new int[2];
                                        boolean isValidID = false;
                                        boolean isValidQuant = false;
                                        int orderProdId1 = -1;
                                        int orderProdQuant1 = -1;
                                        
                                        //Get the ID and the quantity of the first product
                                        while(!isValidID){
                                            System.out.println("Enter the ID of the product for the order");
                                            //validate the input of the id
                                            if (scanner.hasNextInt()) {
                                                orderProdId1 = scanner.nextInt();  
                                                scanner.nextLine();
                                                if(orderProdId1 > 0 && orderProdId1 <= productID){
                                                    isValidID = true;
                                                }else{
                                                    System.out.println("Wrong input.Give a non-negative number");
                                                    scanner.next(); // Clear the invalid input
                                                }
                                            } else {
                                                System.out.println("That's not a valid input. Please try again.");
                                                scanner.next(); // Clear the invalid input
                                            }
                                        }
                                        while(!isValidQuant){
                                            System.out.println("Enter the quantity of the product");
                                            //validate the input of the quantity
                                            if (scanner.hasNextInt()) {
                                                orderProdQuant1 = scanner.nextInt();  
                                                scanner.nextLine();
                                                if(orderProdQuant1 >= 0){
                                                    isValidQuant= true;
                                                }else{
                                                    System.out.println("Wrong input.Give a non-negative number");
                                                    scanner.next(); // Clear the invalid input
                                                }
                                            } else {
                                                System.out.println("That's not a valid input. Please try again.");
                                                scanner.next(); // Clear the invalid input
                                            }
                                        }
                                        
                                        //Find the first product with the same id and add it to the order
                                        for(Product product: products){
                                            if(orderProdId1 == product.getID()){
                                                Product orderProd1 = product;
                                                productArray[0] = orderProd1;
                                                //add the quantity to the array
                                                quantities[0] = orderProdQuant1;
                                            }
                                        }
                                        isValidID = false;
                                        int orderProdId2 = -1;
                                        int orderProdQuant2 = -1;
                                        
                                        //Check if the user wants to add a second product to the order
                                        while(!isValidID){
                                            System.out.println("Add second product's ID(Press 0 if you dont want)");
                                            if (scanner.hasNextInt()) {
                                                orderProdId2 = scanner.nextInt();
                                                scanner.nextLine();
                                                if(orderProdId2 > 0 && orderProdId2 <= productID){                                                  
                                                    isValidID = true;
                                                }else if(orderProdId2 == 0){
                                                    //User doesn't want to add a second product case
                                                    break;
                                                }else{
                                                    System.out.println("Wrong input.Give a non-negative number");
                                                    scanner.next(); //Clear the invalid input
                                                }
                                            } else {
                                                System.out.println("That's not a valid input. Please try again.");
                                                scanner.next(); // Clear the invalid input
                                            }
                                        }
                                        
                                        //if user wants a second product, he gets its quantity 
                                        if(isValidID == true){
                                            isValidQuant = false;
                                            while(!isValidQuant){
                                                System.out.println("Add the quantity of the second product");

                                                 if (scanner.hasNextInt()) {
                                                    orderProdQuant2 = scanner.nextInt();
                                                    scanner.nextLine();
                                                    if(orderProdQuant2 > 0){                                                  
                                                        isValidQuant = true;                                               
                                                    }else{
                                                        System.out.println("Wrong input.Give a positive number");
                                                        scanner.next(); //Clear the invalid input
                                                    }
                                                } else {
                                                    System.out.println("That's not a valid input. Please try again.");
                                                    scanner.next(); // Clear the invalid input
                                                }
                                            } 
                                            
                                            //Find the second product from the id and add it to the order
                                            for(Product product: products){
                                                if(orderProdId2 == product.getID()){
                                                    Product orderProd2 = product;
                                                    productArray[1] = orderProd2;
                                                    //Add the quantity of the second product to the array
                                                    quantities[1] = orderProdQuant2;
                                                }
                                            }

                                        }   
                                        
                                        // Check if at least one product is selected for the order
                                        if(productArray[0] != null){
                                            
                                            //set the order status to pending
                                            boolean status = false;

                                            //Add the new order to the list
                                            orders.add(new Order(++orderID,custOrder, dateTime,productArray,quantities,orderAddress,orderLocker,status,driverOrder));
                                            
                                            //Display order details
                                            System.out.print("Order " + "ID " + orderID + "{ customer's name =" + custOrder.getCustFirstName() + " " + custOrder.getCustLastName() + ", driver's name=" + driverOrder.getDriverFirstName() + " " + driverOrder.getDriverLastName());
                                            
                                            //Display the locker details if the order is being delivered to one of it
                                            if (flagLocker){
                                               System.out.println(", Locker address= " + orderLocker.getLockerAddress() + "Locker's number = " + lockersNumber + "}"); 
                                            }else{
                                               System.out.println("}");
                                            }
                                        }else {
                                            System.out.println("There are no available products to order.");
                                        }
                                    }else{
                                        System.out.println("There are no available products");
                                    }

                                    break;

                                case 10:
                                    boolean validOrderID=false;
                                    int userOrderID = 0;
                                    Driver newDriver = new Driver();
                                    
                                    //Check if the user input a valid order id
                                    while(!validOrderID){
                                        System.out.println("Enter the order ID: ");
                                        if(scanner.hasNextInt()){
                                            userOrderID = scanner.nextInt();
                                            scanner.nextLine();
                                            validOrderID = true;
                                            
                                            //Search order from the list
                                            boolean foundOrder = false;
                                            for (Order order: orders){
                                                if (userOrderID == order.getID()){
                                                    foundOrder = true;
                                                    System.out.println("Change the driver ");
                                                    
                                                    //Display all available drivers
                                                    for (Driver driver: drivers){
                                                        System.out.println(driver.toString());
                                                        System.out.println();
                                                    }
                                                    
                                                    //Enter the new driver's ID and replace him to the order
                                                    System.out.println("Enter the ID of the driver you want to replace the previous driver");
                                                    int newDriverOrder = scanner.nextInt();
                                                    scanner.nextLine();
                                                    
                                                    //Find the user's new driver
                                                    boolean foundDriver = false;
                                                    for (Driver driver: drivers){
                                                        if (newDriverOrder == driver.getID()){
                                                            newDriver = driver;
                                                            foundDriver = true;
                                                            break;
                                                        }
                                                    }
                                                    if(foundDriver){
                                                        order.setDriver(newDriver);
                                                        System.out.println("Driver successfully assigned to order");
                                                    }else{
                                                        System.out.println("Invalid driver ID. Please try again.");
                                                    }
                                                    break; //Exit from the loop if the order was found
                                                }
                                            }
                                            
                                            if(!foundOrder){
                                                System.out.println("Order ID not found. Please enter a valid order ID");
                                                validOrderID = false; // repeat input if the order was not found
                                            }
                                        }else{
                                            System.out.println("Invalid input. Please enter a valid order ID");
                                            scanner.nextLine();
                                        }
                                    }
                                    break;

                                
                                case 11:  
                                    boolean isValid = false;
                                    int searchOrderIdForStatus = 0;
                                    //Change order status based on order ID input
                                    while(!isValid){
                                        System.out.println("Enter the order ID: ");
                                        if(scanner.hasNextInt()){
                                            searchOrderIdForStatus = scanner.nextInt();
                                            scanner.nextLine();

                                            //Loop the order list to find the matching order ID
                                            if(searchOrderIdForStatus > 0 && searchOrderIdForStatus <= orderID){
                                                for (Order order: orders){
                                                    if (searchOrderIdForStatus == order.getID()){ 
                                                        if(order.getLocker() != null){
                                                            order.setStatus(true) ; //Set order status to true (completed)
                                                            order.getLocker().setFirstLockerToEmpty(); //Set locker status to empty
                                                            // Display updated order details
                                                            System.out.println(order.toString());
                                                            System.out.println();
                                                            isValid = true;
                                                            break;
                                                        }else{
                                                            System.out.println("This order is not being delivered to lockers");
                                                            order.setStatus(true);//Set order status to true (completed)
                                                            isValid = true;
                                                            break;
                                                        }

                                                    }

                                                }
                                            }else{
                                                System.out.println("Wrong input. Try again");
                                            }
                                        }else{
                                            System.out.println("Wrong input. Try again");
                                            scanner.next();
                                        }
                                    }
                                    
                                    break;

                                
                                case 12:
                                    // Initialize variables for order details search
                                    int getOrderDetailsID = 0;
                                    boolean isValidInput2 = false;//flag for valid answer received
                                    boolean isValidInput3 = false;//flag for valid id received
                                    Order getOrderDetails = new Order();
                                    int answer = 0;
                                    //Loop until valid input is received
                                    while (!isValidInput2) {
                                        System.out.println("Choose search mode:");
                                        System.out.println("1. By orderID");
                                        System.out.println("2. By customer's name");
                                        if(scanner.hasNextInt()){
                                            answer = scanner.nextInt();
                                            scanner.nextLine();
                                            if(answer == 1){
                                                // Search order by order ID
                                                while(!isValidInput3){
                                                    System.out.println("Enter the order ID: ");
                                                    if(scanner.hasNextInt()){
                                                        getOrderDetailsID = scanner.nextInt();
                                                        scanner.nextLine();

                                                        //Find the order in orders list
                                                        for (Order order: orders){
                                                            if (getOrderDetailsID == order.getID()){
                                                                getOrderDetails = order;
                                                                isValidInput3 = true;
                                                                break;

                                                            }
                                                        }
                                                        if(!isValidInput3){
                                                            System.out.println("Wrong ID. Try again");
                                                        }
                                                    }else{
                                                        System.out.println("Wrong input. Try again");
                                                        scanner.next();
                                                    }
                                                }
                                                isValidInput2 = true;// Valid input and exit loop

                                                //Print order details
                                                System.out.print("Order " + getOrderDetails.getID() + ": " + getOrderDetails.getProducts()[0].getName() + " Quantity: " + getOrderDetails.getQuantities()[0]);
                                                if (getOrderDetails.getProducts()[1] != null ){
                                                    System.out.print(", " + getOrderDetails.getProducts()[1].getName() + " Quantity: " + getOrderDetails.getQuantities()[1]);
                                                }
                                                //Check the order status and print it
                                                if (getOrderDetails.getStatus() == true){
                                                    System.out.print(", order status: completed ");
                                                }else{
                                                    System.out.print(", order status: pending ");
                                                }
                                                //Check where the order is being delivered
                                                if (getOrderDetails.getAddress() == ""){                                   
                                                    System.out.println(", The order is delivering at the locker " + " " + getOrderDetails.getLocker().getID() + " at the address " + getOrderDetails.getLocker().getLockerAddress() );
                                                }else{
                                                    System.out.println(", The order is delivering at customer's place");
                                                }
                                            }else if(answer == 2){
                                                // Search order by customer's name
                                                System.out.println("Enter the name");
                                                System.out.print("First name: ");
                                                String getOrderDetailsFirstName = scanner.nextLine();
                                                System.out.print("Last Name: ");
                                                String getOrderDetailsLastName = scanner.nextLine();

                                                //Find the order in orders list
                                                for (Order order: orders){
                                                    if (getOrderDetailsID == order.getID()){
                                                        getOrderDetails = order;
                                                    }
                                                }
                                                isValidInput2 = true;  //Valid input and exit the loop
                                                //Print order details
                                                System.out.print("Order customer's name" + getOrderDetails.getCustomer().getCustFirstName() + " " + getOrderDetails.getCustomer().getCustLastName() + ": " + getOrderDetails.getProducts()[0].getName() + " " + getOrderDetails.getQuantities()[0]);
                                                if (getOrderDetails.getProducts()[1] != null ){
                                                    System.out.print(", " + getOrderDetails.getProducts()[1].getName() + " " + getOrderDetails.getQuantities()[1]);
                                                }
                                                //Check the order status and print it
                                                if (getOrderDetails.getStatus() == true){
                                                    System.out.print(", order status: completed");
                                                }else{
                                                    System.out.print(", order status: pending");
                                                }
                                                //Check where the order is being delivered and print the destination details
                                                if (getOrderDetails.getAddress() == ""){                                   
                                                    System.out.println(", The order is delivering at the locker " + " " + getOrderDetails.getLocker().getID() + " at the address " + getOrderDetails.getLocker().getLockerAddress() );
                                                }else{
                                                    System.out.println(" The order is delivering at customer's place");
                                                }
                                            }else{
                                                System.out.println("Wrong input. Try again");
                                            }
                                        }else{
                                            System.out.println("Wrong input. Try again");
                                            scanner.next();
                                        }
                                    }
                                    break;

                                case 13:
                                    // Initialize variables for product count and category list
                                    int productQuant = 0;
                                    boolean isValid2 = false;
                                    int answerProductDisplay = 0;
                                    int productCounter = 0;
                                    ArrayList<String> categoryProducts = new ArrayList<String>();
                                    
                                    
                                    for (Product product : products) {
                                        if (!categoryProducts.contains(product.getCategory())) {
                                            categoryProducts.add(product.getCategory());
                                        }
                                    }
                                    //Display total number of orders
                                    System.out.println("The total orders are: " + orders.size());
                                    
                                    //Loop until valid input is received
                                    while(!isValid2){
                                        System.out.println("Do you want to see the total quantity of the products by:\n1. Barcode\n2. Category\n(Enter 1 or 2)");
                                        if(scanner.hasNextInt()){
                                            answerProductDisplay = scanner.nextInt();
                                            scanner.nextLine();
                                        
                                            if (answerProductDisplay == 1){
                                                for (Product product : products) {
                                                    productQuant = 0;

                                                    for (Order order : orders) {
                                                        for (int i = 0; i < order.getProducts().length; i++ ) {
                                                            if (order.getProducts()[i] != null && order.getProducts()[i].getBarcode().equals(product.getBarcode())) {
                                                                productQuant = productQuant + order.getQuantities()[i];
                                                            }
                                                         }
                                                    }
                                                // Count products by barcode
                                                /*
                                                for (Product product: products){
                                                   productCounter = 0; 
                                                   
                                                   for (Order order: orders){
                                                       if(order.getProducts()[0].getBarcode().equals(product.getBarcode()) ){
                                                            productCounter++;
                                                       }
                                                       if(order.getProducts()[1] != null &&  order.getProducts()[1].getBarcode().equals(product.getBarcode()) ){
                                                            productCounter++;
                                                       }                                  
                                                   }
                                                   */
                                                   //Print the barcodes and their quantity
                                                   System.out.println("Barcode " + product.getBarcode() + ": " + productQuant);
                                                }
                                                isValid2 = true; // Exit loop after valid input
                                            }else if (answerProductDisplay == 2){
                                                //Count products by category
                                                 for (String categoryProduct: categoryProducts) {
                                                    productCounter = 0;
                                                    for (Order order : orders) {
                                                        for (int i = 0; i < order.getProducts().length; i++) {
                                                            if (order.getProducts()[i] != null && order.getProducts()[i].getCategory().equals(categoryProduct)) {
                                                                productCounter = productCounter + order.getQuantities()[i];
                                                            }
                                                        }
                                                    }
                                                    //Print the categories and their quantity
                                                    System.out.println("Category: " + categoryProduct + " " + productCounter);

                                                }
                                                isValid2 = true; //Exit loop after valid input
                                            }else{
                                                System.out.println("Wrong input. Try again");
                                            }
                                        }else{
                                            System.out.println("Wrong input.Try again");
                                            scanner.next();
                                        }
                                    }
                                    break;


                                case 14:
                                    // Initialize counters for orders delivered to home and lockers
                                    int ordersToHomeCounter = 0;
                                    int ordersToLockersCounter = 0;
                                    
                                    // Count orders delivered by each driver and their destination
                                    for(Driver driver: drivers){
                                        int orderCounter = 0;
                                        for(Order order: orders){
                                            if(driver.getDriverFirstName() == order.getDriver().getDriverFirstName() && driver.getDriverLastName() == order.getDriver().getDriverLastName()){
                                                orderCounter++;
                                                if(order.getDriver().getDeliversToHome() == true){
                                                    ordersToHomeCounter++;
                                                }else if(order.getDriver().getDeliversToLockers() == true){
                                                    ordersToLockersCounter++;
                                                }
                                            }
                                        }
                                        // Print all the drivers and their total orders
                                        System.out.println("Driver: " + driver.getDriverFirstName() + " " + driver.getDriverLastName() + " " + orderCounter + " orders");
                                    }
                                    //Print the total orders that delivered to customers place 
                                    System.out.println("The total orders that are delivering/delivered at customer's place are " + ordersToHomeCounter);
                                    //Print the total orders that delivered to the lockers
                                    System.out.println("The total orders that are delivering/delivered at the lockers are " + ordersToLockersCounter);
                                    break;



                                case 15:
                                    // Initialize variables for calculating average, max, and min ratings
                                    float totalRatings = 0;
                                    float max = -1;
                                    String maxFirstName = "";
                                    String maxLastName = "";
                                    float min = 11;
                                    String minFirstName = "";
                                    String minLastName = "";
                                    
                                    // Calculate total ratings and find max and min ratings
                                    // Total ratings for 
                                    for(Review review: reviews){
                                        //Calculate total rating for average rating
                                        totalRatings = totalRatings + review.getRating();
                                        // Find max rating
                                        if(max < review.getRating()) {
                                           max = review.getRating();
                                           maxFirstName = review.getCustomer().getCustFirstName();
                                           maxLastName = review.getCustomer().getCustLastName();
                                        }                       
                                        //Find min rating
                                        if(min > review.getRating()) {
                                           min = review.getRating();
                                           minFirstName = review.getCustomer().getCustFirstName();
                                           minLastName = review.getCustomer().getCustLastName();
                                        }
                                    }
                                    
                                    // Display average, max, and min ratings
                                    System.out.println("Average rating: " + totalRatings / reviews.size());
                                    System.out.println("Max rating: " + maxFirstName + " " +  maxLastName + " " + max + " rating");
                                    System.out.println("Min rating: " + minFirstName + " " +  minLastName + " " + min + " rating");
                                    break;

                                case 16:
                                    //Close scanner and exit the system
                                    
                                    System.out.println("Exiting administrator's menu");
                                    
                                    break;
                                    
                                default:
                                    System.out.println("Wrong input. Try again.");
                                    break;
                        } 
                         if (choice2 == 16) {
                            break;
                        }
                    }
                    break;
                case 2:
                    //Customer's menu loop
                    while(true){
                        
                        //Customer's menu choices
                        System.out.println("Choose mode: ");
                        System.out.println("1. Change the address of your order");
                        System.out.println("2. Rate you order");
                        System.out.println("3. Exit");
                        //Validate the user input
                        int choice3 = 0;
                        boolean validchoice3 = false;
                        while(!validchoice3){
                            if(scanner.hasNextInt()){
                                choice3 = scanner.nextInt();
                                scanner.nextLine();
                                validchoice3 = true;
                            }else {
                                System.out.println("That's not a valid input. Please try again.");
                                scanner.next(); // Clear the invalid input
                            }
                        }    

                        switch(choice3){  
                            case 1:
                                int searchOrderID = 0;
                                boolean isValidInput = false;//flag for valid choice
                                boolean isValidId = false;//flag for valid id
                                boolean foundName = false;
                                Order searchOrder = new Order();
                                int answer = 0;
                                //Choose the mode for changing order address
                                while (!isValidInput) {
                                    System.out.println("Choose search mode:");
                                    System.out.println("1. By orderID");
                                    System.out.println("2. By customer's name");
                                    if(scanner.hasNextInt()){
                                        answer = scanner.nextInt();
                                        scanner.nextLine();
                                        //Search by order ID choice
                                        if(answer == 1){
                                            while(!isValidId){
                                                System.out.println("Enter the order ID: ");
                                                if(scanner.hasNextInt()){
                                                    searchOrderID = scanner.nextInt();
                                                    scanner.nextLine();
                                                    //Loop to match the order id with the user id
                                                    for (Order order: orders){
                                                        if (searchOrderID == order.getID()){
                                                            searchOrder = order;
                                                            isValidId = true;
                                                            break;
                                                        }
                                                    }
                                                    if(!isValidId){
                                                            System.out.println("Wrong ID. Try again");
                                                    }
                                                }else{
                                                    System.out.println("Wrong Input. Try again");
                                                    scanner.next();
                                                }
                                            }
                                            isValidInput = true;
                                        //Search by customer's name choice 
                                        }else if(answer == 2){
                                            while(!foundName){
                                                System.out.println("Enter the name");
                                                System.out.print("First name: ");
                                                String searchOrderFirstName = scanner.nextLine();
                                                System.out.print("Last Name: ");
                                                String searchOrderLastName = scanner.nextLine();
                                                //Loop to match the customer's name
                                                for (Order order: orders){
                                                    if (order.getCustomer().getCustFirstName().equals(searchOrderFirstName) && order.getCustomer().getCustFirstName().equals(searchOrderFirstName)){
                                                        searchOrder = order;
                                                        foundName = true;
                                                    }
                                                }
                                                if(!foundName){
                                                    System.out.println("The name was not found try again");
                                                }
                                                isValidInput = true;
                                            }
                                        }else{
                                            System.out.println("Wrong input. Try again");
                                        }
                                         //Change order address if possible
                                        if(isValidInput == true){
                                            if(searchOrder.getAddress() != "" ){
                                                System.out.println("Enter the new address:");
                                                String newOrderAddress = scanner.nextLine();
                                                searchOrder.setAddress(newOrderAddress);
                                                System.out.println("Address updated successfully.");    
                                            }else{
                                                System.out.println("The order will be delivered at the lockers");
                                            }
                                        }
                                
                                    }else{
                                        System.out.println("Wrong input. Try again");
                                        scanner.next();
                                    }
                                    
                                }  
                                break;
                            case 2:
                                boolean flagForRating = false;
                                boolean flagForId = false;
                                int searchOrderIdForRating = 0;
                                while(!flagForId){
                                    System.out.println("Enter your order ID");
                                    if(scanner.hasNextInt()){
                                        searchOrderIdForRating = scanner.nextInt();
                                        scanner.nextLine();
                                        //Rate the order
                                        for (Order order: orders){
                                            if (searchOrderIdForRating == order.getID()){
                                                //Check if order is comppleted
                                                if(order.getStatus() == true){
                                                    //Validate input
                                                    while(!flagForRating){
                                                        System.out.println("Rate our deliver service from 1-10");
                                                        if(scanner.hasNextFloat()){
                                                            float orderRating = scanner.nextInt();
                                                            scanner.nextLine();                                       
                                                            if(orderRating > 0 && orderRating < 10){
                                                                reviews.add(new Review( ++reviewsID, orderRating,order.getCustomer() ));                                           
                                                                flagForRating = true;
                                                            }else{
                                                                System.out.println("Wrong input. Try again");                                                   
                                                            }
                                                        }else{
                                                            System.out.println("Wrong input. Try again");
                                                            scanner.next();
                                                        }
                                                    }    
                                                }else{
                                                    System.out.println("You can't rate your order. It has not been completed yet");
                                                    break;
                                                }
                                                flagForId = true;
                                            }
                                            
                                        }
                                        if(!flagForId){
                                            System.out.println("Wrong ID. Try again");
                                        }
                                    }else{
                                        System.out.println("Wrong input. Try again");
                                        scanner.next();
                                    }
                                }
                                break;

                            case 3:
                                //Exit the system
                               
                                System.out.println("Εxiting customer's menu");
                                break;

                            default:
                                //Warn about incorrect input
                                System.out.println("Wrong input. Try again.");
                                break;

                        } 
                        if (choice3 == 3) {
                            break;
                        }
                    } 
                    break;
                case 3:
                    //Exit the system
                    scanner.close();
                    System.out.println("System exit");
                    return;
                    
                default:
                    //Warn about incorrect input
                    System.out.println("Wrong input. Try again.");
                    break;                
            }
        }
    }
}
