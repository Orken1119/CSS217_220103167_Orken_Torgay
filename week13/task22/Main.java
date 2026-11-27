package week13.task22;

public class Main {
    public static void main(String[] args) {
        EmergencyIntakeFacade intake = new EmergencyIntakeFacade(
            new StandardSeverityIndex(),
            new SpecialistWardMatch()
        );
        intake.admitPatient(new PatientRecord("Aibek", 54, "chest pain"));

        System.out.println();
        intake.setStrategies(new PediatricFastTrack(), new ClosestUnitMatch());
        intake.admitPatient(new PatientRecord("Dana", 7, "fever"));
    }
}

