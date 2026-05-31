package driver;

import java.util.ArrayList;
import java.util.List;
import java.io.*;
import java.util.Scanner;

public class DriverRepository {
    
    private String fileP;

    public DriverRepository(String filePath) {
        this.fileP= filePath;
    }

    public boolean add(Driver driver) {
        List<Driver> drivers = loadAllDrivers();

        for (Driver d : drivers) {

            if (d.getDriverID().equals(driver.getDriverID())) { //If it equals the same as the listed driver....
                return false; // then that means driver with this ID already exists. Don't do anything.
            }
        }

        drivers.add(driver); //otherwise just add it.
        saveAllDrivers(drivers); //Then save to update the file.
        return true; //Finish off from here once successfully added.
    }

    public Driver retrieve(String driverID) {
        for (Driver d : loadAllDrivers()) {

            if (d.getDriverID().equals(driverID)) {
                return d;

            }
        }
        return null;
    }

    public boolean update(Driver driver) {
        List<Driver> drivers = loadAllDrivers();

            for (int i = 0; i < drivers.size(); i++) {
                Driver existing = drivers.get(i);
                 //This is basically a boolean statement to check if whether the driver exists or not
                if (existing.getDriverID().equals(driver.getDriverID())) {
                        //Since name cannot be changed, we must return is name is different 
                        if (!existing.getDriverName().equals(driver.getDriverName())) {
                            return false;
                        }
                        
                        //Since if driver > 10 years experience => licence cannot be changed
                        if (existing.getExperienceYears() > 10
                                && existing.getLicenseType() != driver.getLicenseType()) {
                            return false;
                        }

                        drivers.set(i, driver); // replace the old record 
                        saveAllDrivers(drivers); //Update the file with new driver list
                        return true;
                }
            }
        return false; //No driver exist of record
    }

    public int count() {

        return loadAllDrivers().size();
    }

    //Functions used to interact with the file
    private void saveAllDrivers(List<Driver> drivers) {

        //This function will save the list of drivers to the file specified by fileP
        StringBuilder SB = new StringBuilder();
        //As praciticed in Java Programing, 
        //we can use the text in memory to write to file immediately

        //Looping through drivers and appending details using StringBuilder
        for (Driver d : drivers) {
            SB.append("driverID=").append(d.getDriverID()).append("\n");
            SB.append("name=").append(d.getDriverName()).append("\n");
            SB.append("experienceYears=").append(d.getExperienceYears()).append("\n");
            SB.append("licenseType=").append(d.getLicenseType().name()).append("\n");
            SB.append("address=").append(d.getAddress()).append("\n");
            SB.append("birthdate=").append(d.getBirthdate().toString()).append("\n");
            SB.append("\n");
        }

        //Now we try and convert the SB to string and send it to the file using Print
        try (FileWriter writer = new FileWriter(fileP)) {
            writer.write(SB.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private List<Driver> loadAllDrivers() {
        List<Driver> drivers = new ArrayList<>();

        File file = new File(fileP);

        if (!file.exists()) {
            return drivers; // no file yet -> empty list. This is part of our testing
        }

        //reading every non-blank line from file and storing it in a list of strings
        List<String> lines = new ArrayList<>();

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) { //While true
                String line = scanner.nextLine(); //Read line
                if (!line.trim().isEmpty()) { // if line is not blank (not empty or just spaces)
                    lines.add(line); //if so, add it to the list. 
                }
            }
        } catch (IOException e) { //Make life easier for unit testing. 
            e.printStackTrace();
        }

        //This is a simple loop to read the lines in groups of 6 
        // (since each driver has 6 lines of details) and create a driver object for each group, 
        // then add it to the list of drivers
        for (int i = 0; i + 5 < lines.size(); i += 6) {
            String id      = lines.get(i).split("=", 2)[1]; //This is a simple getID
            String name    = lines.get(i + 1).split("=", 2)[1]; //This is a simple getName
            int exp        = Integer.parseInt(lines.get(i + 2).split("=", 2)[1]); //This is to get the experience as an Int
            String license = lines.get(i + 3).split("=", 2)[1]; //This is for the enums that Omar set up
            String address = lines.get(i + 4).split("=", 2)[1]; //This is a simple getAddress
            String date = lines.get(i + 5).split("=", 2)[1]; // This is for dates such as 01-01-2000

            //Flip date back to dd-MM-yyyy for the constructor
            String[] p = date.split("-");
            String birthdate = p[2] + "-" + p[1] + "-" + p[0]; //All for the driver's birthdate, needed for the constructor 

            //Turn the licence text back into the enum value Driver needs
            LICENSE_TYPES type = LICENSE_TYPES.valueOf(license);

            Driver driver = new Driver(id, name, exp, type, address, birthdate);
            drivers.add(driver);
        }

        return drivers;
    }


}
