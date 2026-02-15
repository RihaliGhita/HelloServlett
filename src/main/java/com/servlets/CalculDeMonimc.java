package com.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.*;
import ex4.metier.Imc;

/**
 * Servlet implementation class CalculDeMonimc
 */
@WebServlet("/CalculDeMonimc")
public class CalculDeMonimc extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public CalculDeMonimc() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    
	/*EX3
	 * protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // récupération des données envoyées par le client
        double poids = Double.parseDouble(request.getParameter("poids"));
        double taille = Double.parseDouble(request.getParameter("taille"));

        // calcul IMC
        double imc = poids / (taille * taille);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
    
	/*EX3
	 * protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		 double poids = Double.parseDouble(request.getParameter("poids"));
		    double taille = Double.parseDouble(request.getParameter("taille"));

		    double imc = poids / (taille * taille);

		    response.setContentType("text/html");
		    PrintWriter out = response.getWriter();

		    out.println("<h2>Votre IMC est : " + imc + "</h2>");
	}*/
    //Ex4:
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double poids = Double.parseDouble(request.getParameter("poids"));
        double taille = Double.parseDouble(request.getParameter("taille"));

        // création objet métier
        Imc imc = new Imc(taille, poids);

        double resultat = imc.calcul();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<h2>Votre IMC est : " + resultat + "</h2>");
    }
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    double poids = Double.parseDouble(request.getParameter("poids"));
	    double taille = Double.parseDouble(request.getParameter("taille"));

	    Imc imc = new Imc(taille, poids);
	    double resultat = imc.calcul();

	    response.setContentType("text/html");
	    PrintWriter out = response.getWriter();
	    out.println("<h2>Votre IMC est : " + resultat + "</h2>");
	}
}
