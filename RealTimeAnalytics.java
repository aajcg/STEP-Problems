import java.util.*;

public class RealTimeAnalytics {

    private Map<String, Integer> pageViews = new HashMap<>();
    private Map<String, Set<String>> uniqueVisitors = new HashMap<>();
    private Map<String, Integer> trafficSource = new HashMap<>();

    public void processEvent(String url, String userId, String source) {

        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        uniqueVisitors
                .computeIfAbsent(url, k -> new HashSet<>())
                .add(userId);

        trafficSource.put(source,
                trafficSource.getOrDefault(source, 0) + 1);
    }

    public List<String> getTopPages() {

        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(pageViews.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        List<String> result = new ArrayList<>();

        for (int i = 0; i < Math.min(10, list.size()); i++)
            result.add(list.get(i).getKey());

        return result;
    }
}