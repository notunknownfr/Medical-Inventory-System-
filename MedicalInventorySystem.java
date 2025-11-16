import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;


public class MedicalInventorySystem {
    public static void main(String[] args) {


        //BASIC OBJECTS INITIALIZATION TO WORK ON

        File medicinerecord = new File("medicinerecord.txt");
        boolean isNewFile = false;
        

        try {
            isNewFile = medicinerecord.createNewFile();}
            
        catch (IOException e) {
            System.out.println("Error while checking or creating file.");}


        // THIS IS USED TO WRITE THE HEADER TO FILE FOR USER'S CONVENIENCE
    
        if (isNewFile) {

            try  {

            FileWriter fileWriter = new FileWriter(medicinerecord, true);
            fileWriter.write("THE DATA IS STORED IN FORMAT Name:Quantity:PricePerItem:Shelf_Number\n\n");
                fileWriter.close();
            } 
            
            catch (IOException e) {
                System.out.println("An error occurred while writing header to" + medicinerecord.getName());
            }}
            showMenu(medicinerecord);
        }


    public static void showMenu(File medicinerecord) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please choose one option number: \n1. Add medicine \n2. Remove medicine\n3. Change medicine's price\n4. Display inventory\n5. Search medicine record\n6. Exit");
    
    try {
        int choice = input.nextInt();
        System.out.println("Your selected option: " + choice);

        switch (choice) {
            case 1:
                AddMedicine(medicinerecord);
                break;
            case 2:
                RemoveMedicine(medicinerecord);
                break;

            case 3:
                ChangeMedicinePrice(medicinerecord);
                break;
            
            case 4:
                DisplayInventory(medicinerecord);
                break;
            case 5:
                search_medicine(medicinerecord);
                break;
            case 6:
                System.out.println("Exiting program.");
                return; 
            default:
                System.out.println("Please enter a valid option number.");
        }
    } catch (InputMismatchException e) {
        input.nextLine();
        System.out.println("Invalid datatype, please enter a number");
    }

    showMenu(medicinerecord);
}


    // function to add record to file  
    public static void AddMedicine(File file) {

    try {
        FileWriter add_value = new FileWriter(file, true);
        Scanner sc = new Scanner(System.in);
        System.out.println("How many medicines do you want to add to inventory?");
        int value = sc.nextInt();
        sc.nextLine();


        for (int i = 0; i < value; i++) {
            System.out.println("\nInitiating data entry for item #" + (i + 1));

            System.out.print("Enter medicine's name: ");
            String medicine_name = sc.nextLine();

            System.out.print("Enter item's quantity to add: ");
            Integer medicine_quantity = sc.nextInt();

            System.out.print("Enter price per item of this medicine: ");
            Double price_per_item = sc.nextDouble();

            System.out.print("Enter shelf number to put this item at: ");
            int shelf_number = sc.nextInt();

            String record = medicine_name + ":" + medicine_quantity + ":" + price_per_item + ":" + shelf_number + "\n";
            add_value.write(record);
            sc.nextLine();
        }

        add_value.close();
        System.out.println("\nMedicine successfully added to " + file.getName());
    } 
    
    catch (IOException e) {
        System.out.println("An error occurred while adding medicine. Please try again.");
    } 
    
    catch (InputMismatchException e) {
        System.out.println("Invalid input. Please enter correct values.");
    }}
          
    
    public static void RemoveMedicine(File file) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the name of medicine you want to remove: ");
        String med_name = input.nextLine().trim();
        System.out.print("Enter the amount to remove: ");
        int med_amount_to_remove = input.nextInt();
    
    if (med_amount_to_remove>0){

        String[] updatedLines = new String[100];
        int lineCount = 0;

        boolean medicineFound = false;
        boolean insufficientStock = false;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            line=reader.readLine();
            updatedLines[lineCount++]=line;

            while ((line = reader.readLine()) != null && lineCount < 100 ) {
                if (!line.contains(":")) {
                    continue;
                }

                String[] med_data = line.trim().split(":");

                if (med_data[0].equalsIgnoreCase(med_name)) {
                    medicineFound = true;
                    int currentStock = Integer.parseInt(med_data[1]);

                    if (med_amount_to_remove > currentStock) {
                        System.out.println("Insufficient stock available.");
                        insufficientStock = true;
                        updatedLines[lineCount++] = line;
                    } 
                    else if (med_amount_to_remove == currentStock) {
                        System.out.println("Medicine fully removed from inventory.");
                
                    } 
                    else {
                        int updatedQuantity = currentStock - med_amount_to_remove;
                        med_data[1] = String.valueOf(updatedQuantity);
                        String updatedLine = String.join(":", med_data);
                        updatedLines[lineCount++] = updatedLine;
                        System.out.println("Medicine stock updated successfully.");
                    }
            }   
            else {
                updatedLines[lineCount++] = line;
            }
        }

                reader.close();

        // Write back only if medicine found and no stock error
        if (medicineFound && !insufficientStock) {
            FileWriter writer = new FileWriter(file, false);
            for (int i = 0; i < lineCount; i++) {
                if (updatedLines[i] != null) {
                    writer.write(updatedLines[i] + "\n");
                }
            }
            writer.close();
        } else if (!medicineFound) {
            System.out.println("Medicine not found in inventory.");
        }

    } catch (IOException e) {
        System.out.println("An error occurred while removing medicine.");
        
    }}
    else{
        System.out.println("please enter a valid number");
    }
}


    public static void ChangeMedicinePrice(File file) {
    Scanner input = new Scanner(System.in);
    System.out.print("Enter the name of medicine to update price: ");
    String med_name = input.nextLine();

    String[] updatedLines = new String[100];
    int lineCount = 0;
    boolean medicineFound = false;

    try {
        BufferedReader reader = new BufferedReader(new FileReader(file));
        
        String line = reader.readLine();
        updatedLines[lineCount++] = line;

        while ((line = reader.readLine()) != null && lineCount < 100) {
            if (!line.contains(":"))
                continue;

            String[] med_data = line.trim().split(":");


            if (med_data[0].equalsIgnoreCase(med_name)) {
                System.out.print("Enter new price for " + med_name + ": ");
                double newPrice = input.nextDouble();
                med_data[2] = String.valueOf(newPrice);
                String updatedLine = String.join(":", med_data);
                updatedLines[lineCount++] = updatedLine;
                medicineFound = true;
                System.out.println("Price updated successfully.");
            } else {
                updatedLines[lineCount++] = line;
            }
        }
        reader.close();

        if (medicineFound) {
            FileWriter writer = new FileWriter(file);
            for (int i = 0; i < lineCount; i++) {
                writer.write(updatedLines[i] + "\n");
            }
            writer.close();
        } else {
            System.out.println("Medicine not found in inventory.");
        }
    } catch (IOException e) {
        System.out.println("An error occurred while updating price.");
    } catch (InputMismatchException e) {
        System.out.println("Invalid input. Please enter a valid price.");
    }
}


    public static void DisplayInventory(File file){

        try {
            Scanner reader= new Scanner(file);
            while (reader.hasNextLine()) {
                String line= reader.nextLine();
                System.out.println(line);
            }
            reader.close();
        }
        
        catch (FileNotFoundException e) {
            System.out.println("error with reading file");
        }}



    public static void search_medicine(File file){
        
        String medicine_name;
        Scanner input= new Scanner(System.in);
        String[] medicine_arr=new String[4];
        String line;
        System.out.println("Enter the name of medicine to get records for:  ");
        medicine_name=input.nextLine();


        try {
            Scanner reader= new Scanner(file);
            while (reader.hasNextLine()){

                line=reader.nextLine();
                medicine_arr=line.trim().split(":");

                if (medicine_name.equalsIgnoreCase(medicine_arr[0])){
                    System.out.println(line);
                    reader.close();
                    break;
                }}} 
        
        catch (FileNotFoundException e) {
    
            System.out.println("File doesn't exist");
}}}
