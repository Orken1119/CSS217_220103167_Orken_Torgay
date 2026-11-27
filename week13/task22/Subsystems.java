package week13.task22;

class PatientRecord {
    final String name;
    final int age;
    final String symptom;

    PatientRecord(String name, int age, String symptom) {
        this.name = name;
        this.age = age;
        this.symptom = symptom;
    }
}

class VitalsMonitor {
    int[] readVitals(PatientRecord p) {
        return p.symptom.contains("chest") ? new int[]{138, 88} : new int[]{96, 97};
    }
}

class LabOrderDispatcher {
    void order(String patient, int urgency) {
        System.out.println("  [Lab] ordered stat panel for " + patient + " (prio=" + urgency + ")");
    }
}

class WardCapacityTracker {
    boolean reserve(String bed) {
        System.out.println("  [Capacity] reserved " + bed);
        return true;
    }
}

class AdmissionNotifier {
    void notifyStaff(String patient, String bed) {
        System.out.println("  [Notify] staff alerted: " + patient + " -> " + bed);
    }
}

