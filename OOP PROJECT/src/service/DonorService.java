package service;

import java.util.ArrayList;
import model.Donor;

public class DonorService implements DonorOperations {
    private ArrayList<Donor> donorList = new ArrayList<Donor>();
    public void addDonor(Donor donor) { donorList.add(donor); }
    public ArrayList<Donor> getAllDonors() { return donorList; }
    public Donor searchDonor(String donorId) {
        for (Donor donor : donorList) {
            if (donor.getDonorId().equals(donorId)) return donor;
        }
        return null;
    }
    public void updateDonor(String donorId, Donor updatedDonor) {
        for (int i = 0; i < donorList.size(); i++) {
            if (donorList.get(i).getDonorId().equals(donorId)) {
                donorList.set(i, updatedDonor); return;
            }
        }
    }
    public void deleteDonor(String donorId) {
        Donor donor = searchDonor(donorId);
        if (donor != null) donorList.remove(donor);
    }
}