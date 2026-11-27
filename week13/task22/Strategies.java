package week13.task22;

interface TriagePriorityStrategy {
    int rankUrgency(int hr, int spo2, int age);
}

class StandardSeverityIndex implements TriagePriorityStrategy {
    @Override
    public int rankUrgency(int hr, int spo2, int age) {
        return (spo2 < 90 || hr > 130) ? 1 : 3;
    }
}

class PediatricFastTrack implements TriagePriorityStrategy {
    @Override
    public int rankUrgency(int hr, int spo2, int age) {
        return age < 12 ? 1 : 2;
    }
}

class MassCasualtyProtocol implements TriagePriorityStrategy {
    @Override
    public int rankUrgency(int hr, int spo2, int age) {
        return spo2 < 85 ? 2 : 1;
    }
}

interface BedMatchingStrategy {
    String pickBed(int urgency, String symptom);
}

class ClosestUnitMatch implements BedMatchingStrategy {
    @Override
    public String pickBed(int urgency, String symptom) {
        return urgency == 1 ? "ER-Bay-1" : "Obs-Bed-4";
    }
}

class SpecialistWardMatch implements BedMatchingStrategy {
    @Override
    public String pickBed(int urgency, String symptom) {
        if (symptom.contains("chest")) return "Cardio-ICU-2";
        return "General-Ward-7";
    }
}
