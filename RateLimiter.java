import java.util.*;

public class RateLimiter {

    class TokenBucket {
        int tokens;
        int maxTokens;
        long lastRefill;
        int refillRate;

        TokenBucket(int maxTokens, int refillRate) {
            this.maxTokens = maxTokens;
            this.tokens = maxTokens;
            this.refillRate = refillRate;
            this.lastRefill = System.currentTimeMillis();
        }

        void refill() {
            long now = System.currentTimeMillis();
            int newTokens = (int)((now - lastRefill) / 1000) * refillRate;

            tokens = Math.min(maxTokens, tokens + newTokens);
            lastRefill = now;
        }
    }

    private Map<String, TokenBucket> buckets = new HashMap<>();

    public boolean checkRateLimit(String clientId) {

        buckets.putIfAbsent(clientId,
                new TokenBucket(1000, 1));

        TokenBucket bucket = buckets.get(clientId);

        bucket.refill();

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }

        return false;
    }
}