import java.util.*;

public class DNSCache {

    class DNSEntry {
        String ipAddress;
        long expiryTime;

        DNSEntry(String ip, long ttl) {
            ipAddress = ip;
            expiryTime = System.currentTimeMillis() + ttl;
        }
    }

    private Map<String, DNSEntry> cache = new HashMap<>();

    public String resolve(String domain) {

        if (cache.containsKey(domain)) {

            DNSEntry entry = cache.get(domain);

            if (System.currentTimeMillis() < entry.expiryTime)
                return entry.ipAddress;

            cache.remove(domain);
        }

        String ip = queryUpstreamDNS(domain);

        cache.put(domain, new DNSEntry(ip, 300000));

        return ip;
    }

    private String queryUpstreamDNS(String domain) {
        return "172.217.14.206";
    }
}