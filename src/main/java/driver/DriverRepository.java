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

        return true;
    }

    public Driver retrieve(String driverID) {

        return null;
    }

    public boolean update(Driver driver) {

        return true;

    }

    public int count() {

        return 0;
    }

    //Functions used to interact with the file
    private void saveAllDrivers(List<Driver> drivers) {
    }

    private List<Driver> loadAllDrivers() {
        return new ArrayList<>();
    }


}
