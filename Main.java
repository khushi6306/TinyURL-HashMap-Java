public class Main {
    public static void main(String[] args) {

        TinyURL service = new TinyURL();

        String shortUrl = service.encode("https://google.com");

        System.out.println("Short URL: " + shortUrl);

        // simulate clicks
        service.decode(shortUrl);
        service.decode(shortUrl);
        service.decode(shortUrl);

        String original = service.decode(shortUrl);
        System.out.println("Original URL: " + original);

        System.out.println("Clicks: " + service.getClickCount(shortUrl));
    }
}