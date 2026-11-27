package week13.task13;

public class DataAccessFacade {
    private final QuerySanitizer sanitizer = new QuerySanitizer();
    private final MemoryCacheStore cache = new MemoryCacheStore();
    private final ConnectionPool pool = new ConnectionPool();
    private final QueryMetricsRecorder metrics = new QueryMetricsRecorder();
    private CachePolicyStrategy strategy;

    public DataAccessFacade(CachePolicyStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(CachePolicyStrategy strategy) {
        this.strategy = strategy;
    }

    public String executeQuery(String sql, String params) {
        String cleanSql = sanitizer.clean(sql);
        String key = cleanSql + "::" + params;
        String cached = cache.get(key);
        if (cached != null) {
            metrics.record(true);
            return cached;
        }
        metrics.record(false);
        String res = pool.runDb(cleanSql, params);
        cache.put(key, res, strategy);
        return res;
    }
}

