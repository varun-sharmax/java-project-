package model;

import java.time.LocalDate;
import enums.VaccinationStatus;

public class VaccinationRecord {
    private String recordId;
    private String petId;
    private String vaccineId;
    private LocalDate vaccinationDate;
    private LocalDate nextDoseDate;
    private VaccinationStatus status;

    public VaccinationRecord() {
    }

    public VaccinationRecord(String recordId, String petId, String vaccineId,
                             LocalDate vaccinationDate, LocalDate nextDoseDate,
                             VaccinationStatus status) {
        this.recordId = recordId;
        this.petId = petId;
        this.vaccineId = vaccineId;
        this.vaccinationDate = vaccinationDate;
        this.nextDoseDate = nextDoseDate;
        this.status = status;
    }

    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getPetId() { return petId; }
    public void setPetId(String petId) { this.petId = petId; }

    public String getVaccineId() { return vaccineId; }
    public void setVaccineId(String vaccineId) { this.vaccineId = vaccineId; }

    public LocalDate getVaccinationDate() { return vaccinationDate; }
    public void setVaccinationDate(LocalDate vaccinationDate) { this.vaccinationDate = vaccinationDate; }

    public LocalDate getNextDoseDate() { return nextDoseDate; }
    public void setNextDoseDate(LocalDate nextDoseDate) { this.nextDoseDate = nextDoseDate; }

    public VaccinationStatus getStatus() { return status; }
    public void setStatus(VaccinationStatus status) { this.status = status; }

    @Override
    public String toString() {
        return "Record ID: " + recordId
                + "\nPet ID: " + petId
                + "\nVaccine ID: " + vaccineId
                + "\nVaccination Date: " + vaccinationDate
                + "\nNext Dose Date: "
                + (nextDoseDate == null ? "Not specified" : nextDoseDate)
                + "\nStatus: " + status;
    }
}
