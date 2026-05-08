package com.nms;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        pw.println("<h2>Add Two Numbers</h2>");
        pw.println("<form method='post' action='add'>");
        pw.println("Enter Number 1: <input type='text' name='t1'/><br><br>");
        pw.println("Enter Number 2: <input type='text' name='t2'/><br><br>");
        pw.println("<input type='submit' value='Add'/>");
        pw.println("</form>");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter pw = response.getWriter();

        try {
            int num1 = Integer.parseInt(request.getParameter("t1"));
            int num2 = Integer.parseInt(request.getParameter("t2"));
            int result = num1 + num2;

            pw.println("<h2>Result = " + result + "</h2>");
        } catch (Exception e) {
            pw.println("<h2>Invalid input</h2>");
        }
    }
}