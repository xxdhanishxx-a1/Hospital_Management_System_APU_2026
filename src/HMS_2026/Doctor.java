package HMS_2026;

import java.io.*;
import java.util.*;

// INHERITANCE: (Keywords extends)
// The Doctor class inherits all the protected variables (UserID, UserName, etc.) and methods from the User class. 
// No need to write the basic user details.

public class Doctor extends User {
    // ENCAPSULATION:
    // These variables are 'private', meaning they can ONLY be accessed from within this 
    // specific Doctor class.
    // If the GUI wants to know the doctor's specialty, it must ask permission via the getSpeciality() getter method.

    private String speciality, consultationRoom, depID;   
    // Constructor
    public Doctor(String userID, String userName, String userEmail, String userPhoneNum,
                  String userPassword, String speciality,
                  String consultationRoom, String depID) {
        
        // INHERITANCE:
        // "super()" calls the constructor of the parent class (User). 
        // It passes the basic user details up to the parent to handle, while this 
        // Doctor class handles only the specific doctor details below.
                 
        super(userID, userName, userEmail, userPhoneNum, userPassword);
        this.speciality = speciality;
        this.consultationRoom = consultationRoom;
        this.depID = depID;
    }
    
     
    // POLYMORPHISM: (Dynamic polymorphism which happens between parent and child class.)
    // Method Overriding.
    @Override
    public String getRole() {
        return "Doctor";
    }
    
    // Getters and setters. (Encapsulation)
    public String getSpeciality() {
        return speciality;
    }

    public String getConsultationRoom() {
        return consultationRoom;
    }

    public String getDepID() {
        return depID;
    }
    
    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }
    

    public void setDepID(String depID) {
        this.depID = depID;
    }
    

    // Log patient vital signs method. (Fucntion that belongs to a particular class.)
    public boolean logVitals(String patientID, String bp, String temp, String pulse) {
        String date = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String record = UserID + "," + patientID + "," + date + ",VITALS," + bp + "," + temp + "," + pulse;
        return appendToFile("medical_records.txt", record);
    }

    // Write consultation notes method.
    public boolean writeNotes(String patientID, String notes) {
        String record = UserID + "," + patientID + ",NOTES," + notes;
        return appendToFile("medical_records.txt", record);
    }

    // Issue prescription method.
    public boolean issuePrescription(String prescriptionID, String patientID,
        String medicationName, String dosage, String quantity) {
        String date = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new Date());
        String record = prescriptionID + "," + UserID + "," + patientID + "," + date + ","
                + medicationName + "," + dosage + "," + quantity;
        return appendToFile("prescriptions.txt", record);
    }

    // Request lab test / imaging method.
    public boolean requestLabTest(String patientID, String testType, String reason) {
        String requestID = "LAB" + System.currentTimeMillis();
        String date = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        String record = requestID + "," + UserID + "," + patientID + "," + date + "," + testType + ",Pending," + reason;
        return appendToFile("lab_requests.txt", record);
    }

    // AppendToFile method.
    private boolean appendToFile(String fileName, String line) {
        
        // EXCEPTION HANDLING (Try-Catch):
        // Java's I/O operations (like writing to a text file) are built to throw an 
        // IOException if something goes wrong (Example: The file is locked, missing, or corrupt). 
        
        // Instead of crashing the whole application, we "catch" the exception that Java 
        // automatically generates. This allows us to handle the error in this case, 
        // by returning 'false' so the GUI can show a friendly error message to the user, 
        // rather than breaking the program.
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName, true))) {
            bw.write(line);
            bw.newLine();
            return true;
        } catch (IOException e) {
            System.out.println("Error writing to " + fileName + ": " + e.getMessage());
            return false;
        }
    }
    
    // DeletePrescription method.
    public boolean deletePrescription(String patientID, String date, String medication, String dosage, String quantity) {
        File file = new File("prescriptions.txt");
        java.util.List<String> lines = new java.util.ArrayList<>();
        boolean removed = false;

        //Step 1: Read everything into memory, skipping the one matching line
         
         // TRY-WITH-RESOURCES:
         // We put the BufferedReader inside the parenthesis of the 'try'. 
         // This ensures the file is automatically closed when we are done, even if an error occurs.

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line = reader.readLine(); // Header
            if (line != null) lines.add(line);

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] tokens = line.split(",");
                if (tokens.length >= 7) {
                    String recordPatientID = tokens[2].trim();
                    String recordDate = tokens[3].trim();
                    String recordMedication = tokens[4].trim();
                    String recordDosage = tokens[5].trim();
                    String recordQuantity = tokens[6].trim();

                    if (!removed && recordPatientID.equalsIgnoreCase(patientID)
                                 && recordDate.equals(date)
                                 && recordMedication.equalsIgnoreCase(medication)
                                 && recordDosage.equalsIgnoreCase(dosage)
                                 && recordQuantity.equalsIgnoreCase(quantity)) {
                        removed = true;
                        continue; // Skip adding this line = it gets deleted.
                    }
                }
                lines.add(line);
            }
        } catch (IOException e) {
            System.err.println("Error reading prescriptions.txt: " + e.getMessage());
            return false;
        }

        if (!removed) {
            return false; // No matching record, nothing to write back
        }

        // Step 2: Overwrite the original file with the updated list
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
            for (String l : lines) {
                writer.write(l);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Error writing prescriptions.txt: " + e.getMessage());
            return false;
        }

        return true;
    }

       
    // LogConsultation method.
    // Logs a full consultation record (vitals + notes) in one row, matching medical_records.txt's format
    public boolean logConsultation(String patientID, String bp, String temp, String pulse, String fever, String notes) {
        String recordID = "REC" + System.currentTimeMillis(); // Simple unique ID
        String date = new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
        String record = recordID + "," + UserID + "," + patientID + "," + date + "," + bp + "," + temp + "," + pulse + "," + fever + "," + notes;
        return appendToFile("medical_records.txt", record);
    }  
    
    
    // DeleteConsultation method.
    public boolean deleteConsultation(String patientID, String date, String bp, String temp, String pulse, String fever, String notes) {
    File file = new File("medical_records.txt");
    java.util.List<String> lines = new java.util.ArrayList<>();
    boolean removed = false;
    
     // CATCHING SYSTEM EXCEPTIONS:
     // If "medical_records.txt" was accidentally deleted by a user, Java will throw a FileNotFoundException (which is a type of IOException). 
     // The system will catch the result and safely return 'false'.

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        String line = reader.readLine(); // Header
        if (line != null) lines.add(line);

        while ((line = reader.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] tokens = line.split(",");
            // Medical_records.txt: RecordID,DoctorID,PatientID,Date,BloodPressure,Temperature,Pulse,Fever,ConsultationNotes
            if (tokens.length >= 9) {
                String recordPatientID = tokens[2].trim();
                String recordDate = tokens[3].trim();
                String recordBP = tokens[4].trim();
                String recordTemp = tokens[5].trim();
                String recordPulse = tokens[6].trim();
                String recordFever = tokens[7].trim();
                String recordNotes = tokens[8].trim();

                if (!removed && recordPatientID.equalsIgnoreCase(patientID)
                             && recordDate.equals(date)
                             && recordBP.equals(bp)
                             && recordTemp.equals(temp)
                             && recordPulse.equalsIgnoreCase(pulse)
                             && recordFever.equalsIgnoreCase(fever)
                             && recordNotes.equals(notes)) {
                    removed = true;
                    continue;
                }
            }
            lines.add(line);
        }
    } catch (IOException e) {
        System.err.println("Error reading medical_records.txt: " + e.getMessage());
        return false;
    }

    if (!removed) {
        return false;
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
        for (String l : lines) {
            writer.write(l);
            writer.newLine();
        }
    } catch (IOException e) {
        System.err.println("Error writing medical_records.txt: " + e.getMessage());
        return false;
    }

    return true;
    }
    
   
    
}