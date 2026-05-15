package com.attendease;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/AttendanceServlet")
public class AttendanceServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int total = Integer.parseInt(request.getParameter("total"));

        int attended = Integer.parseInt(request.getParameter("attended"));

        double percentage = ((double) attended / total) * 100;

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body style='font-family:Arial;text-align:center;padding-top:50px;'>");

        out.println("<h1>Attendance Percentage</h1>");

        out.println("<h2>" + percentage + "%</h2>");

        out.println("</body></html>");
    }
}