package week13.task17;

public interface MatchmakingStrategy {
    String matchRule(int mmr, int pingMs);
    MatchmakingStrategy broaderFallback();
}

class StrictSkillMmrStrategy implements MatchmakingStrategy {
    @Override
    public String matchRule(int mmr, int pingMs) {
        return "MMR +-50 around " + mmr;
    }

    @Override
    public MatchmakingStrategy broaderFallback() {
        return new LowLatencyPriorityStrategy();
    }
}

class LowLatencyPriorityStrategy implements MatchmakingStrategy {
    @Override
    public String matchRule(int mmr, int pingMs) {
        return "Ping < " + (pingMs + 25) + "ms, MMR +-200";
    }

    @Override
    public MatchmakingStrategy broaderFallback() {
        return new CasualQuickFillStrategy();
    }
}

class CasualQuickFillStrategy implements MatchmakingStrategy {
    @Override
    public String matchRule(int mmr, int pingMs) {
        return "Any open lobby";
    }

    @Override
    public MatchmakingStrategy broaderFallback() {
        return null;
    }
}

