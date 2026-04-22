import java.util.*;

public class TinyURL {

    private Map<Integer, List<Pair>> map = new HashMap<>();
    private Map<String, String> longToShort = new HashMap<>();
    private Map<String, Integer> clickCount = new HashMap<>();
    private int counter = 1;

    private static final String DOMAIN = "http://tiny.url/";

    private int getHash(String key) {
        return Math.abs(key.hashCode());
    }

    public String encode(String longUrl) {

        // ✅ Avoid duplicates
        if (longToShort.containsKey(longUrl)) {
            return DOMAIN + longToShort.get(longUrl);
        }

        String shortKey = Base62.encode(counter++);
        int hash = getHash(shortKey);

        map.putIfAbsent(hash, new ArrayList<>());

        // ✅ Collision handling (chaining)
        for (Pair p : map.get(hash)) {
            if (p.shortKey.equals(shortKey)) {
                return encode(longUrl);
            }
        }

        map.get(hash).add(new Pair(shortKey, longUrl));

        // ✅ Store mappings
        longToShort.put(longUrl, shortKey);
        clickCount.put(shortKey, 0);

        return DOMAIN + shortKey;
    }

    public String decode(String shortUrl) {

        String key = shortUrl.replace(DOMAIN, "");
        int hash = getHash(key);

        if (!map.containsKey(hash)) return null;

        for (Pair p : map.get(hash)) {
            if (p.shortKey.equals(key)) {

                // ✅ Increment clicks
                clickCount.put(key, clickCount.get(key) + 1);

                return p.longUrl;
            }
        }

        return null;
    }

    public int getClickCount(String shortUrl) {
        String key = shortUrl.replace(DOMAIN, "");
        return clickCount.getOrDefault(key, 0);
    }
}