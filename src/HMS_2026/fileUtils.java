/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;
import java.io.*;
import java.util.*;
// ABSTRACTION and UTILITY DESIGN: 
// Instead of making the GUI or User classes handle the messy and complex logic 
// of opening, reading and closing text files, it "abstract" (hide) that complexity 
// into this single Utility class.
// Other classes simply call fileUtils.loadAllUsers() and get the data they need.

public class fileUtils {
    
        // Dcotor Role
        // Reads users.txt and maps UserID - Array of user record fields
    
        // Line 1: Declares a public, static method that will return a Dictionary of users.
        // Line 2: Creates that empty Dictionary in memory, using a HashMap(An interface which search userID really fast),
        // where the Key is the UserID and the Value is an array containing all of that user's information.
    
        // Key and Value pair to access the data.
        // It is more faster compare to array.
    
        public static Map<String, String[]> loadAllUsers() {
            Map<String, String[]> users = new HashMap<>();
            
             // TRY-CATCH (System Exceptions):
             // Here we use a 'try-with-resources' block. We do not throw our own exceptions 
             // because Java's FileReader is already programmed to throw an IOException if 
             // "users.txt" is missing or unreadable.
             // We just need to 'catch' what the system throws. If it fails, we catch the error, print a safe message to the 
             // console, and return an empty map, preventing the whole application from crashing.

            try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
                String line;
                br.readLine(); // Skip header row: UserID,Role,Name,Email,Phone,Password,Age
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] data = line.split(",", -1);
                    if (data.length > 0) {
                        users.put(data[0].trim(), data);
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading users.txt: " + e.getMessage());
            }
            return users;
        }

        // Returns each patient formatted as "ID - Name", Example: "P001 - Nurul Izzah"
        public static String[] loadPatientList() {
            ArrayList<String> patients = new ArrayList<>();
            try (BufferedReader br = new BufferedReader(new FileReader("users.txt"))) {
                String line;
                br.readLine(); // Skip header row
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        continue;
                    }
                    String[] data = line.split(",", -1);
                    // Field index 0 = UserID, Field index 1 = Role, Field index 2 = Name
                    if (data.length >= 3 && "Patient".equalsIgnoreCase(data[1].trim())) {
                        patients.add(data[0].trim() + " - " + data[2].trim());
                    }
                }
            } catch (IOException e) {
                System.err.println("Error loading patient list: " + e.getMessage());
            }
            return patients.toArray(new String[0]);
        }
        
        // Updates one user's row in users.txt and rewrites the whole file
        public static boolean updateUser(String userID, String[] updatedRow) {
            File inputFile = new File("users.txt");
            java.util.List<String> lines = new java.util.ArrayList<>();

            // 1. Read the file into memory and update the target line
            try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) {
                        lines.add(line);
                        continue;
                    }

                    String[] data = line.split(",");
                    if (data[0].trim().equalsIgnoreCase(userID.trim())) {
                        // Replace matching row with joined updated data
                        lines.add(String.join(",", updatedRow));
                    } else {
                        lines.add(line);
                    }
                }
            } catch (IOException e) {

                // GRACEFUL ERROR HANDLING: (The program should not crash but should be able to keep running and handle the problem quietly.)
                // By catching the system's IOException, we can safely return 'false'.
                // The GUI can then see this 'false' and show a user-friendly JOptionPane 
                // error message ("Update failed!") instead of the system freezing.

                System.err.println("Error reading users.txt: " + e.getMessage());
                return false;
            }

            // 2. Overwrite users.txt with updated content
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(inputFile, false))) {
                for (String l : lines) {
                    writer.write(l);
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Error writing users.txt: " + e.getMessage());
                return false;
            }

            return true;
        }
        
        
        // DepID method so that when changing the doctor's role, it can change the department ID also relevent to the particular new role.

        public static String getDepIDBySpeciality(String speciality) {
            if (speciality == null) return "DEP001";
            
            // Normalize string: convert to lower case and collapse multiple spaces into one
            String target = speciality.trim().replaceAll("\\s+", " ").toLowerCase();

            try (BufferedReader br = new BufferedReader(new FileReader("departments.txt"))) {
                String line;
                br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;

                    String[] data = line.split(",");
                    if (data.length >= 3) {
                        String fileDepID = data[0].trim();
                        String fileSpeciality = data[2].trim().replaceAll("\\s+", " ").toLowerCase();

                        if (fileSpeciality.equals(target)) {
                            return fileDepID; // Will successfully return DEP004
                        }
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading departments.txt: " + e.getMessage());
            }

            return "DEP001"; // Fallback default
        }
        
        // Reads doctor.txt and maps UserID -> [UserID, Speciality, ConsultationRoom, DepID]
        public static Map<String, String[]> loadDoctorDetails() {
            Map<String, String[]> doctors = new HashMap<>();
            try (BufferedReader br = new BufferedReader(new FileReader("doctor.txt"))) {
                String line;
                br.readLine(); // skip header
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] data = line.split(",", -1);
                    if (data.length >= 4) {
                        doctors.put(data[0].trim(), data);
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading doctor.txt: " + e.getMessage());
            }
            return doctors;
        }

        // Updates one doctor's row in doctor.txt
        public static boolean updateDoctor(String userID, String[] updatedRow) {
            File file = new File("doctor.txt");
            List<String> lines = new ArrayList<>();

            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    if (line.trim().isEmpty()) { lines.add(line); continue; }
                    String[] data = line.split(",");
                    if (data[0].trim().equalsIgnoreCase(userID.trim())) {
                        lines.add(String.join(",", updatedRow));
                    } else {
                        lines.add(line);
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading doctor.txt: " + e.getMessage());
                return false;
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, false))) {
                for (String l : lines) {
                    writer.write(l);
                    writer.newLine();
                }
            } catch (IOException e) {
                System.err.println("Error writing doctor.txt: " + e.getMessage());
                return false;
            }

            return true;
        }
        
        
        // Looks up the assigned Medical Manager's name for a given doctor from doctor_assignments.txt.
        // Returns null if the doctor has no assignment yet.
        public static String getManagerNameForDoctor(String doctorID) {
            try (BufferedReader br = new BufferedReader(new FileReader("doctor_assignments.txt"))) {
                String line;
                br.readLine(); // skip header
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] data = line.split(",");
                    if (data.length >= 4 && data[0].trim().equalsIgnoreCase(doctorID.trim())) {
                        return data[3].trim(); // ManagerName column
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading doctor_assignments.txt: " + e.getMessage());
            }
            return null; // no assignment found
        }
        
        // Returns every distinct speciality currently listed in departments.txt
        public static String[] loadSpecialityList() {
            java.util.LinkedHashSet<String> specialities = new java.util.LinkedHashSet<>(); // preserves order, no duplicates
            try (BufferedReader br = new BufferedReader(new FileReader("departments.txt"))) {
                String line;
                br.readLine(); // skip header
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] data = line.split(",");
                    if (data.length >= 3) {
                        specialities.add(data[2].trim()); // Speciality column
                    }
                }
            } catch (IOException e) {
                System.err.println("Error reading departments.txt: " + e.getMessage());
            }
            return specialities.toArray(new String[0]);
        }
        
        // Appends a brand-new row to doctor.txt for a newly created doctor account from admin staff.
        public static boolean addDoctorDetails(String[] newRow) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("doctor.txt", true))) {
                bw.write(String.join(",", newRow));
                bw.newLine();
                return true;
            } catch (IOException e) {
                System.err.println("Error adding doctor details: " + e.getMessage());
                return false;
            }
        }
        
        
 
        // Medical Manager Role
        public static java.util.Map loadMedicalManagerDetails() {
            java.util.Map map = new java.util.HashMap<>();
            java.io.File file = new java.io.File("medicalmanager.txt");
            if (!file.exists()) return map;

            try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    String[] tokens = line.split(",");
                    if (tokens.length > 0) {
                        map.put(tokens[0].trim(), tokens);
                    }
                }
            } catch (java.io.IOException e) {
                System.err.println("Error reading medicalmanager.txt: " + e.getMessage());
            }
            return map;
        }
        
        //Patient Role
        public static Map<String, String[]> loadPatientDetails() {
        Map<String, String[]> patientDetailsMap = new HashMap<>();
        File file = new File("patients.txt"); // Adjust filename/path if yours is named differently

        if (!file.exists()) {
            System.out.println("patients.txt not found.");
            return patientDetailsMap;
        }

        // PECIFIC EXCEPTIONS (FileNotFoundException):
        // We catch a 'FileNotFoundException' instead of a general IOException.
        // We let the Scanner class try to find the file. If it doesn't exist, the system 
        // throws this specific error, and we catch it to log a precise error message.

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] data = line.split(","); // Assuming CSV format: PatientID, details...
                if (data.length > 0) {
                    patientDetailsMap.put(data[0].trim(), data);
                }
            }
        } catch (FileNotFoundException e) {
            System.err.println("Error reading patients file: " + e.getMessage());
        }
            return patientDetailsMap;
        }
        
        
        //Admin Role
        // Appends a new user row directly to users.txt
        public static boolean addUser(String[] newRow) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("users.txt", true))) {
                bw.write(String.join(",", newRow));
                bw.newLine();
                return true;
            } catch (IOException e) {
                System.err.println("Error adding user: " + e.getMessage());
                return false;
            }
        }

    }


