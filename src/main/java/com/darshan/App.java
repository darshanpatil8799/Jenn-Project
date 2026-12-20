package com.darshan;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

public class App {

    private static final Instant START_TIME = Instant.now();
    private static final AtomicLong REQUEST_COUNT = new AtomicLong(0);

    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", App::homePage);
        server.createContext("/health", App::health);
        server.createContext("/api/status", App::statusApi);
        server.setExecutor(Executors.newFixedThreadPool(10));
        server.start();

        System.out.println("==============================================");
        System.out.println(" Jenkins CI/CD DemoApp started successfully");
        System.out.println(" Port      : " + port);
        System.out.println(" Host/Pod  : " + hostName());
        System.out.println(" Java      : " + System.getProperty("java.version"));
        System.out.println("==============================================");
    }

    private static void homePage(HttpExchange exchange) throws IOException {
        if (!"/".equals(exchange.getRequestURI().getPath())) {
            send(exchange, 404, "text/plain; charset=utf-8", "404 - Page Not Found");
            return;
        }

        long requests = REQUEST_COUNT.incrementAndGet();

        String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Jenkins CI/CD DemoApp | Darshan Patil</title>
                <style>
                    *{margin:0;padding:0;box-sizing:border-box;font-family:Inter,'Segoe UI',Arial,sans-serif}
                    :root{--bg:#06111f;--panel:#0b1d33;--panel2:#0e2745;--line:#1c4169;--text:#f4f8fc;--muted:#9db4ca;--orange:#ff9900;--green:#35d07f;--blue:#4da3ff}
                    body{min-height:100vh;color:var(--text);background:radial-gradient(900px 500px at 85% -10%,#16406e 0,transparent 60%),radial-gradient(700px 420px at -10% 20%,#3a2703 0,transparent 55%),var(--bg)}
                    a{color:inherit;text-decoration:none}
                    .topbar{height:72px;display:flex;align-items:center;justify-content:space-between;padding:0 6%;border-bottom:1px solid rgba(255,255,255,.08);background:rgba(6,17,31,.72);backdrop-filter:blur(14px);position:sticky;top:0;z-index:10}
                    .brand{display:flex;align-items:center;gap:13px}
                    .mark{width:42px;height:42px;border-radius:12px;display:grid;place-items:center;background:linear-gradient(135deg,var(--orange),#ff6a00);font-weight:900;color:#111827;font-size:20px;box-shadow:0 10px 28px rgba(255,153,0,.28)}
                    .brand h2{font-size:19px;line-height:1}.brand p{font-size:11px;letter-spacing:.14em;color:var(--muted);text-transform:uppercase;margin-top:5px}
                    .live{display:flex;align-items:center;gap:9px;padding:9px 15px;border:1px solid rgba(53,208,127,.4);background:rgba(53,208,127,.1);color:#7ee8ae;border-radius:999px;font-size:13px;font-weight:700}
                    .dot{width:9px;height:9px;border-radius:50%;background:var(--green);box-shadow:0 0 0 0 rgba(53,208,127,.7);animation:pulse 1.8s infinite}
                    @keyframes pulse{70%{box-shadow:0 0 0 9px rgba(53,208,127,0)}100%{box-shadow:0 0 0 0 rgba(53,208,127,0)}}
                    main{max-width:1220px;margin:auto;padding:58px 24px 34px}
                    .hero{display:grid;grid-template-columns:1.25fr .75fr;gap:28px;align-items:stretch}
                    .hero-card,.panel{background:linear-gradient(180deg,rgba(255,255,255,.045),rgba(255,255,255,.015));border:1px solid rgba(120,170,220,.18);border-radius:24px;padding:34px;box-shadow:0 24px 70px rgba(0,0,0,.28)}
                    .eyebrow{display:inline-flex;gap:8px;align-items:center;color:#ffc266;background:rgba(255,153,0,.1);border:1px solid rgba(255,153,0,.32);padding:8px 13px;border-radius:999px;font-size:12px;font-weight:800;letter-spacing:.13em}
                    h1{font-size:clamp(42px,6vw,68px);line-height:1.02;letter-spacing:-.035em;margin:22px 0 16px}
                    h1 span{background:linear-gradient(90deg,var(--orange),#ffd166);-webkit-background-clip:text;background-clip:text;color:transparent}
                    .lead{color:#c3d4e6;font-size:18px;line-height:1.75;max-width:720px}
                    .actions{display:flex;gap:12px;flex-wrap:wrap;margin-top:28px}
                    .btn{padding:13px 20px;border-radius:12px;font-weight:800;font-size:14px;border:1px solid var(--line);background:#102a47}
                    .btn.primary{background:var(--orange);color:#161006;border-color:var(--orange)}
                    .btn.social{background:#111827;color:#fff;border-color:#334155}
                    .btn.linkedin{background:#0a66c2;border-color:#0a66c2}
                    .btn:hover{transform:translateY(-2px);filter:brightness(1.08)}
                    .btn{transition:.2s ease}
                    .runtime h3,.section-title{font-size:15px;letter-spacing:.12em;text-transform:uppercase;color:#dbeafe;margin-bottom:20px}
                    .row{display:flex;justify-content:space-between;gap:18px;padding:14px 0;border-bottom:1px solid rgba(255,255,255,.07);font-size:14px}
                    .row:last-child{border-bottom:0}.row span{color:var(--muted)}.row b{text-align:right;word-break:break-all}
                    .ok{color:#7ee8ae!important}
                    .section{margin-top:28px}
                    .pipeline{display:grid;grid-template-columns:repeat(6,1fr);gap:14px}
                    .stage{position:relative;background:var(--panel);border:1px solid var(--line);border-radius:18px;padding:22px 14px;text-align:center;overflow:hidden}
                    .stage:before{content:"";position:absolute;inset:0 0 auto;height:3px;background:linear-gradient(90deg,var(--orange),var(--blue))}
                    .stage:not(:last-child):after{content:"›";position:absolute;right:-13px;top:42%;font-size:30px;color:var(--orange);font-weight:900;z-index:2}
                    .num{width:34px;height:34px;margin:0 auto 13px;border-radius:50%;display:grid;place-items:center;background:rgba(255,153,0,.13);color:#ffc266;font-weight:900;border:1px solid rgba(255,153,0,.35)}
                    .stage h4{font-size:15px;margin-bottom:6px}.stage p{font-size:12px;color:var(--muted);line-height:1.5}
                    .check{margin-top:14px;color:#7ee8ae;font-size:12px;font-weight:800}
                    .grid{display:grid;grid-template-columns:repeat(3,1fr);gap:16px}
                    .flow{display:grid;grid-template-columns:repeat(9,1fr);gap:10px;align-items:stretch}
                    .flow-step{background:#0d2137;border:1px solid var(--line);border-radius:16px;padding:18px 8px;text-align:center;position:relative}
                    .flow-step:not(:last-child):after{content:'›';position:absolute;right:-13px;top:34%;color:var(--orange);font-size:28px;font-weight:900;z-index:2}
                    .flow-step b{display:block;font-size:14px;margin-bottom:7px}.flow-step span{font-size:11px;color:var(--muted);line-height:1.45;display:block}
                    @media(max-width:950px){.flow{grid-template-columns:repeat(3,1fr)}.flow-step:after{display:none}}
                    .metric{background:var(--panel);border:1px solid var(--line);border-radius:20px;padding:25px}
                    .metric small{color:var(--muted);text-transform:uppercase;letter-spacing:.12em;font-weight:800}
                    .metric strong{display:block;font-size:30px;margin:13px 0 7px;letter-spacing:-.03em}
                    .metric p{color:var(--muted);line-height:1.6;font-size:14px}
                    footer{display:flex;justify-content:space-between;gap:18px;flex-wrap:wrap;max-width:1220px;margin:auto;padding:24px;color:#7f97ad;font-size:13px}
                    footer b{color:#e5eef7}
                    @media(max-width:950px){.hero{grid-template-columns:1fr}.pipeline{grid-template-columns:repeat(3,1fr)}.stage:after{display:none}.grid{grid-template-columns:1fr}}
                    @media(max-width:560px){.topbar{padding:0 18px}.live{font-size:11px;padding:8px 10px}.hero-card,.panel{padding:24px}.pipeline{grid-template-columns:repeat(2,1fr)}main{padding:34px 16px}}
                </style>
                </head>
                <body>
                <header class="topbar">
                    <div class="brand">
                        <div class="mark">D</div>
                        <div><h2>Darshan Patil</h2><p>DevOps &amp; AWS Cloud</p></div>
                    </div>
                    <div class="live"><span class="dot"></span> APPLICATION RUNNING</div>
                </header>

                <main>
                    <section class="hero">
                        <div class="hero-card">
                            <div class="eyebrow">● JENKINS CI/CD &nbsp;•&nbsp; DOCKER &nbsp;•&nbsp; KUBERNETES</div>
                            <h1>Production-style<br><span>CI/CD DemoApp</span></h1>
                            <p class="lead">Source code is checked out from GitHub, built with Maven, analysed by SonarQube, packaged as a Docker image, pushed to Docker Hub and deployed on Kubernetes through Jenkins.</p>
                            <div class="actions">
                                <a class="btn primary" href="/health">Check Health</a>
                                <a class="btn" href="/api/status">View Live Status API</a>
                                <a class="btn social" href="https://github.com/darshanpatil8799" target="_blank" rel="noopener noreferrer">GitHub ↗</a>
                                <a class="btn social linkedin" href="https://www.linkedin.com/in/darshan-devops" target="_blank" rel="noopener noreferrer">LinkedIn ↗</a>
                            </div>
                        </div>

                        <aside class="panel runtime">
                            <h3>Live Runtime</h3>
                            <div class="row"><span>Status</span><b class="ok">● Healthy</b></div>
                            <div class="row"><span>Pod / Host</span><b>__HOSTNAME__</b></div>
                            <div class="row"><span>Container Port</span><b>__PORT__</b></div>
                            <div class="row"><span>Java Version</span><b>__JAVA__</b></div>
                            <div class="row"><span>Uptime</span><b id="uptime">__UPTIME__</b></div>
                            <div class="row"><span>Page Requests</span><b id="requests">__REQUESTS__</b></div>
                            <div class="row"><span>Started At</span><b>__STARTED__</b></div>
                        </aside>
                    </section>

                    <section class="section panel">
                        <h3 class="section-title">Deployment Pipeline</h3>
                        <div class="pipeline">
                            <div class="stage"><div class="num">1</div><h4>GitHub</h4><p>Source code checkout</p><div class="check">✓ COMPLETED</div></div>
                            <div class="stage"><div class="num">2</div><h4>Jenkins</h4><p>Pipeline automation</p><div class="check">✓ COMPLETED</div></div>
                            <div class="stage"><div class="num">3</div><h4>Maven</h4><p>Compile &amp; package JAR</p><div class="check">✓ COMPLETED</div></div>
                            <div class="stage"><div class="num">4</div><h4>SonarQube</h4><p>Code quality analysis</p><div class="check">✓ COMPLETED</div></div>
                            <div class="stage"><div class="num">5</div><h4>Docker Hub</h4><p>Image build &amp; push</p><div class="check">✓ COMPLETED</div></div>
                            <div class="stage"><div class="num">6</div><h4>Kubernetes</h4><p>Rolling deployment</p><div class="check">✓ RUNNING</div></div>
                        </div>
                    </section>

                    <section class="section grid">
                        <div class="metric"><small>Build</small><strong>Successful</strong><p>Maven created the executable JAR with the correct Main-Class manifest.</p></div>
                        <div class="metric"><small>Container Image</small><strong>Docker Ready</strong><p>Image repository: darshanpatil0507/demo, tagged using the Jenkins build number.</p></div>
                        <div class="metric"><small>Deployment</small><strong>K8s Running</strong><p>Kubernetes readiness probe checks this application on port 8080.</p></div>
                    </section>
                    <section class="section panel">
                        <h3 class="section-title">Architecture Flow</h3>
                        <div class="flow">
                            <div class="flow-step"><b>Developer</b><span>Code push</span></div>
                            <div class="flow-step"><b>GitHub</b><span>Jenn-Project</span></div>
                            <div class="flow-step"><b>Jenkins</b><span>CI/CD pipeline</span></div>
                            <div class="flow-step"><b>Maven</b><span>JAR build</span></div>
                            <div class="flow-step"><b>SonarQube</b><span>Quality check</span></div>
                            <div class="flow-step"><b>Docker</b><span>Image build</span></div>
                            <div class="flow-step"><b>Docker Hub</b><span>Image store</span></div>
                            <div class="flow-step"><b>Kubernetes</b><span>2 Pods deploy</span></div>
                            <div class="flow-step"><b>User</b><span>Port 30080</span></div>
                        </div>
                    </section>
                </main>

                <footer>
                    <div>Deployed by <b>Darshan Patil</b></div>
                    <div>AWS • Docker • Kubernetes • Terraform • Jenkins</div>
                    <div><a href="https://github.com/darshanpatil8799" target="_blank" rel="noopener noreferrer"><b>GitHub</b></a> &nbsp;•&nbsp; <a href="https://www.linkedin.com/in/darshan-devops" target="_blank" rel="noopener noreferrer"><b>LinkedIn</b></a></div>
                </footer>

                <script>
                    async function refreshStatus(){
                        try{
                            const response = await fetch('/api/status');
                            const data = await response.json();
                            document.getElementById('uptime').textContent = data.uptime;
                            document.getElementById('requests').textContent = data.requests;
                        }catch(error){}
                    }
                    setInterval(refreshStatus, 5000);
                </script>
                </body>
                </html>
                """
                .replace("__HOSTNAME__", escapeHtml(hostName()))
                .replace("__PORT__", System.getenv().getOrDefault("PORT", "8080"))
                .replace("__JAVA__", System.getProperty("java.version"))
                .replace("__UPTIME__", uptime())
                .replace("__REQUESTS__", String.valueOf(requests))
                .replace("__STARTED__", formattedStartTime());

        send(exchange, 200, "text/html; charset=utf-8", html);
    }

    private static void health(HttpExchange exchange) throws IOException {
        send(exchange, 200, "text/plain; charset=utf-8", "OK");
    }

    private static void statusApi(HttpExchange exchange) throws IOException {
        String json = """
                {
                  "application": "Jenkins CI/CD DemoApp",
                  "status": "UP",
                  "pod": "__HOSTNAME__",
                  "port": __PORT__,
                  "javaVersion": "__JAVA__",
                  "uptime": "__UPTIME__",
                  "requests": __REQUESTS__,
                  "startedAt": "__STARTED__"
                }
                """
                .replace("__HOSTNAME__", escapeJson(hostName()))
                .replace("__PORT__", System.getenv().getOrDefault("PORT", "8080"))
                .replace("__JAVA__", System.getProperty("java.version"))
                .replace("__UPTIME__", uptime())
                .replace("__REQUESTS__", String.valueOf(REQUEST_COUNT.get()))
                .replace("__STARTED__", formattedStartTime());

        send(exchange, 200, "application/json; charset=utf-8", json);
    }

    private static String hostName() {
        String hostname = System.getenv("HOSTNAME");
        if (hostname != null && !hostname.isBlank()) {
            return hostname;
        }
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (Exception e) {
            return "kubernetes-pod";
        }
    }

    private static String uptime() {
        Duration duration = Duration.between(START_TIME, Instant.now());
        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();
        long seconds = duration.toSecondsPart();

        if (hours > 0) {
            return hours + "h " + minutes + "m " + seconds + "s";
        }
        if (minutes > 0) {
            return minutes + "m " + seconds + "s";
        }
        return seconds + "s";
    }

    private static String formattedStartTime() {
        return DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm:ss a")
                .withZone(ZoneId.of("Asia/Kolkata"))
                .format(START_TIME) + " IST";
    }

    private static void send(HttpExchange exchange, int status, String contentType, String body)
            throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", contentType);
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(status, bytes.length);
        try (OutputStream output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }

    private static String escapeHtml(String value) {
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
