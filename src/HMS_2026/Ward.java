package HMS_2026;

public class Ward extends HospitalAsset {

    public Ward(
            String assetId,
            String assetName,
            String location,
            String status,
            String allocationDetails) {

        super(
                assetId,
                assetName,
                location,
                status,
                allocationDetails
        );
    }

    @Override
    public String getAssetType() {
        return "Ward";
    }
}