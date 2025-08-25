package javaclass.Week5;

public class MedicalRecordSystem {

    static class MedicalRecord {
        private String diagnosis;
        private String treatment;

        public MedicalRecord(String diagnosis, String treatment) {
            this.diagnosis = diagnosis;
            this.treatment = treatment;
        }

        public void viewRecord() {
            System.out.println("Diagnosis: " + diagnosis);
            System.out.println("Treatment: " + treatment);
        }

        public void updateRecord(String newDiagnosis, String newTreatment) {
            this.diagnosis = newDiagnosis;
            this.treatment = newTreatment;
        }
    }

    static class Patient {
        String name;
        MedicalRecord record;

        public Patient(String name, MedicalRecord record) {
            this.name = name;
            this.record = record;
        }

        public void viewMyRecord() {
            System.out.println("=== Medical Record for " + name + " ===");
            record.viewRecord();
            System.out.println();
        }
    }

    static class Doctor {
        String name;

        public Doctor(String name) {
            this.name = name;
        }

        public void updateRecord(Patient patient, String newDiagnosis, String newTreatment) {
            System.out.println("Doctor " + name + " is updating the record of " + patient.name);
            patient.record.updateRecord(newDiagnosis, newTreatment);
            System.out.println("Update complete.\n");
        }
    }

    // Main method
    public static void main(String[] args) {
        MedicalRecord record1 = new MedicalRecord("Common Cold", "Rest and Vitamin C");
        Patient patient1 = new Patient("Ram Yadav", record1);
        Doctor doctor1 = new Doctor("Dr. Dilli Joshi");
        patient1.viewMyRecord();
        doctor1.updateRecord(patient1, "Seasonal Flu", "Antiviral medication");
        patient1.viewMyRecord();
    }
}
