package service;

import java.util.ArrayList;

import model.Donor;

public interface DonorOperations {
    void addDonor(Donor donor);
    ArrayList<Donor> getAllDonors();
    Donor searchDonor(String donorId);
    void updateDonor(String donorId, Donor updatedDonor);
    void deleteDonor(String donorId);
}