/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;

public final class HospitalAssetFactory {

    private HospitalAssetFactory() {
    }

    public static HospitalAsset createAsset(
            String assetId,
            String assetName,
            String assetType,
            String location,
            String status,
            String allocationDetails)
            throws ValidationException {

        if (assetType == null || assetType.isBlank()) {
            throw new ValidationException("Please select an asset type.");
        }

        switch (assetType.trim().toLowerCase()) {
            case "consultation room":
                return new ConsultationRoom(assetId, assetName, location, status, allocationDetails);
            case "ward":
                return new Ward(assetId, assetName, location, status, allocationDetails);
            case "laboratory":
                return new Laboratory(assetId, assetName, location, status, allocationDetails);
            case "x-ray/imaging room":
            case "imaging room":
                return new ImagingRoom(assetId, assetName, location, status, allocationDetails);
            default:
                throw new ValidationException("Unsupported asset type: " + assetType);
        }
    }
}