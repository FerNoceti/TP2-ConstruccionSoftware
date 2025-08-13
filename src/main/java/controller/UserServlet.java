package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Usuario;
import service.UsuarioService;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.getWriter().write("{\"message\": \"Servlet funcionando. Usa POST para enviar datos.\", \"method\": \"GET\"}");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Configurar encoding para caracteres especiales
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        
        // Obtener parámetros
        String nombre = request.getParameter("nombre");
        String email = request.getParameter("email");
        
        // Debug: imprimir parámetros recibidos
        System.out.println("Nombre recibido: " + nombre);
        System.out.println("Email recibido: " + email);
        
        UsuarioService servicio = new UsuarioService();
        
        response.setContentType("application/json;charset=UTF-8");
        
        // Validar parámetros
        if (nombre == null || email == null || nombre.trim().isEmpty() || email.trim().isEmpty()) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            Map<String, Object> errorResponse = servicio.generarRespuestaError("Nombre y email son requeridos", nombre, email);
            
            try (PrintWriter out = response.getWriter()) {
                out.print("{");
                out.print("\"success\": false,");
                out.print("\"error\": \"" + errorResponse.get("error") + "\",");
                out.print("\"nombre\": \"" + errorResponse.get("nombre") + "\",");
                out.print("\"email\": \"" + errorResponse.get("email") + "\",");
                out.print("\"timestamp\": \"" + errorResponse.get("timestamp") + "\"");
                out.print("}");
            }
        } else {
            // Crear objeto Usuario
            Usuario usuario = new Usuario(nombre.trim(), email.trim());
            Map<String, Object> successResponse = servicio.procesarUsuario(usuario);
            @SuppressWarnings("unchecked")
            Map<String, String> data = (Map<String, String>) successResponse.get("data");
            
            try (PrintWriter out = response.getWriter()) {
                out.print("{");
                out.print("\"success\": true,");
                out.print("\"data\": {");
                out.print("\"nombre\": \"" + escapeJson(data.get("nombre")) + "\",");
                out.print("\"email\": \"" + escapeJson(data.get("email")) + "\",");
                out.print("\"mensaje\": \"" + escapeJson(data.get("mensaje")) + "\",");
                out.print("\"status\": \"" + escapeJson(data.get("status")) + "\",");
                out.print("\"timestamp\": \"" + escapeJson(data.get("timestamp")) + "\"");
                out.print("}");
                out.print("}");
            }
         }
     }
     
     // Método auxiliar para escapar caracteres especiales en JSON
     private String escapeJson(String value) {
         if (value == null) {
             return "null";
         }
         return value.replace("\\", "\\\\")
                    .replace("\"", "\\\"")
                    .replace("\n", "\\n")
                    .replace("\r", "\\r")
                    .replace("\t", "\\t");
     }
}