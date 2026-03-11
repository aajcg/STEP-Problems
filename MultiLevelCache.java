import java.util.*;

public class MultiLevelCache {

    private LinkedHashMap<String,String> L1 =
            new LinkedHashMap<>(10000,0.75f,true);

    private Map<String,String> L2 = new HashMap<>();

    public String getVideo(String videoId){

        if(L1.containsKey(videoId))
            return L1.get(videoId);

        if(L2.containsKey(videoId)){

            String data = L2.get(videoId);
            L1.put(videoId,data);
            return data;
        }

        String data = queryDatabase(videoId);

        L2.put(videoId,data);

        return data;
    }

    private String queryDatabase(String videoId){
        return "VideoData";
    }
}