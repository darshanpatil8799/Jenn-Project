package com.darshan;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {
    public static void main(String[] args) throws IOException {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", exchange -> {
            String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Jenkins CI/CD DemoApp</title>
                <style>
                  * { margin:0; padding:0; box-sizing:border-box; font-family:'Segoe UI', Arial, sans-serif; }
                  body { background:#0a1628; min-height:100vh; display:flex; flex-direction:column; align-items:center; justify-content:flex-start; padding:28px 20px 40px; gap:24px; }
                  .card { background:#0d2137; border:1px solid #16324f; border-radius:18px; padding:44px 48px; max-width:900px; width:100%; box-shadow:0 20px 60px rgba(0,0,0,.45); }
                  .architecture { max-width:900px; width:100%; }
                  .architecture h2 { color:#fff; font-size:26px; margin-bottom:16px; text-align:center; }
                  .architecture img { width:100%; border-radius:16px; border:1px solid #16324f; display:block; }
                  .badge { display:inline-block; background:#0b3b3b; color:#2dd4bf; padding:7px 16px; border-radius:999px; font-size:14px; font-weight:600; margin-bottom:22px; }
                  h1 { color:#2dd4bf; font-size:38px; margin-bottom:20px; }
                  p { color:#c7d5e4; font-size:17px; line-height:1.65; margin-bottom:26px; }
                  .pipeline { color:#c7d5e4; font-size:15px; }
                  .pipeline span { color:#5aa9e6; font-family:Consolas, monospace; }
                </style>
                </head>
                <body>
                  <div class="card">
                    <div class="badge">Application is running</div>
                    <h1>Jenkins CI/CD DemoApp</h1>
                    <p>This Spring Boot application was built with Maven, packaged with Docker, and is ready to deploy on Kubernetes.</p>
                    <div class="pipeline">Pipeline: <span>GitHub &rarr; Jenkins &rarr; Maven &rarr; SonarQube &rarr; Docker Hub &rarr; Kubernetes</span></div>
                  </div>
                  <div class="architecture">
                    <h2>CI/CD Architecture Diagram</h2>
                    <img src="https://raw.githubusercontent.com/darshanpatil8799/Jenn-Project/main/docs/Jenn_Project_CICD_Architecture_Simple.png" alt="Complete CI/CD Architecture Diagram">
                  </div>
                </body>
                </html>
                """;
            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });
        server.createContext("/health", exchange -> {
            byte[] bytes = "OK".getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });
        server.setExecutor(null);
        server.start();
        System.out.println("Server started on port " + port);
    }
}
