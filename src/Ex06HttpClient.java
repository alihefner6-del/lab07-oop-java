import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

public class Ex06HttpClient {
    private static final String WEATHER_URL =
            "https://api.open-meteo.com/v1/forecast?latitude=42.87&longitude=74.59&current_weather=true";

    public static void main(String[] args) {
        sendGetRequest(WEATHER_URL, Duration.ofSeconds(10));

        // Примеры проверки сценариев ошибок (можно раскомментировать по очереди):
        // sendGetRequest("ht tp://bad-url", Duration.ofSeconds(5));
        // sendGetRequest(WEATHER_URL, Duration.ofMillis(1));
        // sendGetRequest("https://api.open-meteo.com/v1/nonexistent-endpoint", Duration.ofSeconds(10));
    }

    private static void sendGetRequest(String url, Duration timeout) {
        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(timeout)
                .build();

        try {
            URI uri = URI.create(url);

            HttpRequest request = HttpRequest.newBuilder(uri)
                    .timeout(timeout)
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            int status = response.statusCode();

            if (status < 200 || status >= 300) {
                System.out.println("HTTP error: " + status);
                return;
            }

            String body = response.body();
            String preview = body.length() > 200 ? body.substring(0, 200) + "..." : body;
            System.out.println("status: " + status);
            System.out.println("body: " + preview);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        } catch (HttpTimeoutException e) {
            System.out.println("Request failed: timeout");
        } catch (IOException e) {
            System.out.println("Request failed: connection error (" + e.getMessage() + ")");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Request interrupted");
        }
    }
}