/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;

public abstract class HospitalAsset {

    private String assetId;
    private String assetName;
    private String location;
    private String status;
    private String allocationDetails;

    protected HospitalAsset(
            String assetId,
            String assetName,
            String location,
            String status,
            String allocationDetails) {

        this.assetId = assetId;
        this.assetName = assetName;
        this.location = location;
        this.status = status;
        this.allocationDetails = allocationDetails;
    }

    public abstract String getAssetType();

    public String getAssetId() {
        return assetId;
    }

    public void setAssetId(String assetId) {
        this.assetId = assetId;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAllocationDetails() {
        return allocationDetails;
    }

    public void setAllocationDetails(
            String allocationDetails) {

        this.allocationDetails = allocationDetails;
    }

    public boolean canBeAllocated() {
        return status != null
                && status.equalsIgnoreCase("Available");
    }

    public String toFileString() {
        return String.join(
                ",",
                clean(assetId),
                clean(assetName),
                clean(getAssetType()),
                clean(location),
                clean(status),
                clean(allocationDetails)
        );
    }

    private String clean(String value) {
        if (value == null) {
            return "";
        }

        return value
                .replace(",", " ")
                .replace("\r", " ")
                .replace("\n", " ")
                .trim();
    }

    @Override
    public String toString() {
        return assetId + " - "
                + assetName + " - "
                + getAssetType();
    }
}
