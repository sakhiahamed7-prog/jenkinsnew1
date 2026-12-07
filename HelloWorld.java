
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.util
public class HelloWorld {

    public static void main(String[] args) throws Exception {

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8081), 0);

        server.createContext("/", exchange -> {

            String html = """
                <html>
                <head>
                    <title>My Java Application</title>
                </head>
                <body>
                    <h1>Welcome to My Java Application!</h1>
                    <h2>Hello from GitHub</h2>
                    <h3>Successfully deployed using Jenkins CI/CD</h3>
                </body>
                </html>
                """;

            exchange.getResponseHeaders()
                .set("Content-Type", "text/html; charset=UTF-8");

            byte[] response = html.getBytes("UTF-8");

            exchange.sendResponseHeaders(200, response.length);

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });

        server.start();

        System.out.println("Application running on port 8081");
    }
}
