package week14.task18;

import java.time.Instant;

public interface DatabaseChannel {
    void execute(String statement);
    void release();
}

class PhysicalDbConnection {
    private boolean open = true;

    void runSql(String sql) {
        if (!open) throw new IllegalStateException("connection closed");
        System.out.println("  [PhysicalDB] " + sql);
    }

    void close() {
        open = false;
        System.out.println("  [PhysicalDB] physical connection closed");
    }
}

class SmartConnectionProxy implements DatabaseChannel {
    private final PhysicalDbConnection phys;
    private int refs = 0;

    SmartConnectionProxy(PhysicalDbConnection phys) {
        this.phys = phys;
    }

    DatabaseChannel acquire() {
        refs++;
        System.out.println("  [Proxy] ref++ -> " + refs);
        return this;
    }

    @Override
    public void execute(String statement) {
        System.out.println("  [Audit " + Instant.now() + "] " + statement);
        phys.runSql(statement);
    }

    @Override
    public void release() {
        if (refs > 0) refs--;
        System.out.println("  [Proxy] ref-- -> " + refs);
        if (refs == 0) {
            phys.close();
        }
    }
}

