package notificaciones;

public class NotificacionWhatsApp implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("Enviando mensaje de WhatsApp a " + destinatario + "...");
        System.out.println("Asunto: Notificación de actividad reciente");
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Urgente!");
        System.out.println();
    }
}
