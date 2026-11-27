package week13.task22;

public class EmergencyIntakeFacade {
    private final VitalsMonitor vitals = new VitalsMonitor();
    private final LabOrderDispatcher labs = new LabOrderDispatcher();
    private final WardCapacityTracker capacity = new WardCapacityTracker();
    private final AdmissionNotifier notifier = new AdmissionNotifier();
    private TriagePriorityStrategy triage;
    private BedMatchingStrategy bedMatch;

    public EmergencyIntakeFacade(TriagePriorityStrategy triage, BedMatchingStrategy bedMatch) {
        this.triage = triage;
        this.bedMatch = bedMatch;
    }

    public void setStrategies(TriagePriorityStrategy triage, BedMatchingStrategy bedMatch) {
        this.triage = triage;
        this.bedMatch = bedMatch;
    }

    public void admitPatient(PatientRecord patient) {
        int[] v = vitals.readVitals(patient);
        int urgency = triage.rankUrgency(v[0], v[1], patient.age);
        String bed = bedMatch.pickBed(urgency, patient.symptom);
        capacity.reserve(bed);
        labs.order(patient.name, urgency);
        notifier.notifyStaff(patient.name, bed);
    }
}

