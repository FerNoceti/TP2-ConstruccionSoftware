package service;

import model.Usuario;
import java.util.HashMap;
import java.util.Map;

public class UsuarioService {

    // Método para procesar usuario y generar respuesta
    public Map<String, Object> procesarUsuario(Usuario usuario) {
        Map<String, Object> respuesta = new HashMap<>();
        Map<String, String> datos = new HashMap<>();

        String mensaje = "Bienvenido " + usuario.getNombre() + "! Tu email es: " + usuario.getEmail();

        // Construir estructura de respuesta
        datos.put("nombre", usuario.getNombre());
        datos.put("email", usuario.getEmail());
        datos.put("mensaje", mensaje);
        datos.put("timestamp", java.time.LocalDateTime.now().toString());
        datos.put("status", "activo");

        respuesta.put("success", true);
        respuesta.put("data", datos);

        return respuesta;
    }

    // Método para generar respuesta de error
    public Map<String, Object> generarRespuestaError(String mensaje, String nombre, String email) {
        Map<String, Object> respuesta = new HashMap<>();

        respuesta.put("success", false);
        respuesta.put("error", mensaje);
        respuesta.put("nombre", nombre != null ? nombre : "null");
        respuesta.put("email", email != null ? email : "null");
        respuesta.put("timestamp", java.time.LocalDateTime.now().toString());

        return respuesta;
    }

    @Deprecated
    public String generarMensajeBienvenida(Usuario usuario) {
        return "Bienvenido " + usuario.getNombre() + "! Tu email es: " + usuario.getEmail();
    }
}
