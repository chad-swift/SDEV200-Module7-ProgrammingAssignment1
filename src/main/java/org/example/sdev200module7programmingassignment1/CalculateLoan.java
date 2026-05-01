package org.example.sdev200module7programmingassignment1;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

// LoanCalculate form and servlet
// This program run a form on a webserver and invokes a servlet to calculate a loan
// given the Loan class
// Chad Swift
// SDEV200-50P
// Module 6 Assignment 2

// servlet
@WebServlet(name = "CalculateLoan", value = "/CalculateLoan")
public class CalculateLoan extends HttpServlet {

    // we dont' need to init anything
    public void init() {
    }

    // make a GET request to the server
    @Override
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // response type
        response.setContentType("text/html");
        // make a PrintWriter to make the output
        PrintWriter out = response.getWriter();

        // grab the params and convert them so we can do math on them
        int loanAmount = Integer.parseInt(request.getParameter("loanAmount"));
        double interestRate = Double.parseDouble(request.getParameter("interestRate"));
        int numberOfYears = Integer.parseInt(request.getParameter("numberOfYears"));

        // make a new loan object
        Loan loan = new Loan(interestRate, numberOfYears, loanAmount);
        // save out the final numbers as variables
        double monthlyPayment = loan.getMonthlyPayment();
        double totalPayment = loan.getTotalPayment();

        // output
        out.println(
                "<b>Loan Amount: </b>" + loanAmount +
                        "<br> <b>Annual Interest Rate:</b> " + interestRate +
                        "<br> <b>Number of Years: </b>" + numberOfYears +
                        "<br> <b>Monthly Payment: </b>" + monthlyPayment +
                        "<br> <b>Total Payment: </b>" + totalPayment
        );
        // close the printWriter
        out.close();
    }

    public void destroy() {
    }
}