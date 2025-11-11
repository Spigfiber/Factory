package notificaciones;

public class NotificacionSMS implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("Enviando SMS a " + destinatario + "...");
        System.out.println("Asunto: Aviso de pago");
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Evite la suspensión del servicio realizando el pago hoy mismo.");
        System.out.println();
    }
}
