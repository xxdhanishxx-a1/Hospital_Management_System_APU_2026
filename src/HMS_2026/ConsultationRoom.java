/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package HMS_2026;

public class ConsultationRoom extends HospitalAsset {

    public ConsultationRoom(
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
        return "Consultation Room";
    }
}
