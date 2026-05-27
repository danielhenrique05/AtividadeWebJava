package com.example.demo.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/simulation")
public class SimulationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        double valorVeiculo =
                Double.parseDouble(request.getParameter("valorVeiculo"));

        double pagamento =
                Double.parseDouble(request.getParameter("pagamento"));

        double taxa =
                Double.parseDouble(request.getParameter("taxa"));

        int meses =
                Integer.parseInt(request.getParameter("months"));

        double valorFinanciado = valorVeiculo - pagamento;

        double rate = taxa / 100;

        double parcelado =
                valorFinanciado *
                (rate * Math.pow(1 + rate, meses)) /
                (Math.pow(1 + rate, meses) - 1);

        double totalPagar = parcelado * meses;

        double jurosTotal = totalPagar - valorFinanciado;

        request.setAttribute("parcelado", parcelado);
        request.setAttribute("totalPagar", totalPagar);
        request.setAttribute("jurosTotal", jurosTotal);

        request.getRequestDispatcher("results.jsp")
               .forward(request, response);
    }
}