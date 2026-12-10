package HMS_2026;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public final class HospitalAssetFileManager {
    
    private static final Path ASSETS_FILE = Paths.get("hospital_assets.txt");


    private HospitalAssetFileManager() {
    }

    public static List<HospitalAsset> loadAssets() throws IOException {

        List<HospitalAsset> assets = new ArrayList<>();

        if (!Files.exists(ASSETS_FILE)) {
            return assets;
        }

        try 
            (BufferedReader reader = Files.newBufferedReader(ASSETS_FILE, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }
                
                if (lineNumber == 1) {   // Skip the header row
                    continue;
                }

                String[] data =
                        line.split(",", -1);

                // Supports the old five-field format
                // and the new six-field format
                if (data.length != 5
                        && data.length != 6) {

                    throw new IOException(
                            "Invalid asset record at line "
                                    + lineNumber
                    );
                }

                String allocationDetails;

                if (data.length == 6) {
                    allocationDetails = data[5];
                } else {
                    allocationDetails = "Unallocated";
                }

                try {
                    HospitalAsset asset =
                            HospitalAssetFactory.createAsset(
                                    data[0],
                                    data[1],
                                    data[2],
                                    data[3],
                                    data[4],
                                    allocationDetails
                            );

                    assets.add(asset);

                } catch (ValidationException ex) {
                    throw new IOException(
                            "Invalid asset at line "
                                    + lineNumber
                                    + ": "
                                    + ex.getMessage(),
                            ex
                    );
                }
            }
        }

        return assets;
    }

    public static void saveAssets(List<HospitalAsset> assets)
        throws IOException {
        Path parentDir = ASSETS_FILE.getParent();
        if (parentDir != null) {
            Files.createDirectories(parentDir);
        }

    Path temporaryFile = Files.createTempFile(
            ASSETS_FILE.getParent(),
            "hospital_assets_",
            ".tmp"
    );

    try {
        try (BufferedWriter writer =
                Files.newBufferedWriter(
                        temporaryFile,
                        StandardCharsets.UTF_8,
                        StandardOpenOption.TRUNCATE_EXISTING,
                        StandardOpenOption.WRITE)) {

            for (HospitalAsset asset : assets) {
                writer.write(asset.toFileString());
                writer.newLine();
            }
        }

        try {
            Files.move(
                    temporaryFile,
                    ASSETS_FILE,
                    StandardCopyOption.REPLACE_EXISTING,
                    StandardCopyOption.ATOMIC_MOVE
            );
        } catch (AtomicMoveNotSupportedException ex) {
            Files.move(
                    temporaryFile,
                    ASSETS_FILE,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }

    } catch (IOException ex) {
        try {
            Files.deleteIfExists(temporaryFile);
        } catch (IOException cleanupException) {
            ex.addSuppressed(cleanupException);
        }

        throw ex;
    }
}
    public static String getFileLocation() {

        return ASSETS_FILE
                .toAbsolutePath()
                .toString();
    }
}