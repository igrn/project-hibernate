package com.javarush.movie.controller;

import com.javarush.movie.common.annotation.Servlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

import java.io.IOException;
import java.io.PrintWriter;

@Servlet("")
@RequiredArgsConstructor
public class PipelineServlet extends HttpServlet {
    private final ScenarioRunner scenarioRunner;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html; charset=UTF-8");
        boolean executed = "true".equals(req.getParameter("done"));

        try (PrintWriter out = resp.getWriter()) {
            out.println("""
                    <!DOCTYPE html>
                    <html lang="en">
                    <head>
                        <meta charset="UTF-8">
                        <title>Pipeline Runner</title>
                        <style>
                            body { font-family: sans-serif; margin: 40px; }
                            button { padding: 12px 24px; font-size: 16px; cursor: pointer; }
                            .msg { color: green; margin-top: 16px; font-weight: bold; }
                        </style>
                    </head>
                    <body>
                        <h2>Business Pipeline</h2>
                        <form method="post" action="%s/">
                            <button type="submit">Run Pipeline</button>
                        </form>
                    """.formatted(req.getContextPath()));

            if (executed) {
                out.println("<div class='msg'>Pipeline executed! " +
                            "Check Tomcat console logs for details.</div>");
            }
            out.println("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        scenarioRunner.runPipeline();
        resp.sendRedirect(req.getContextPath() + "/?done=true");
    }
}
