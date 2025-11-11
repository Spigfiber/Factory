package notificaciones;

public class NotificacionEmail implements Notificacion {

    @Override
    public void enviar(String destinatario, String mensaje) {
        System.out.println("Enviando correo a " + destinatario + "...");
        System.out.println("Asunto: Actividad inusual detectada en tu cuenta");
        System.out.println("Mensaje: " + mensaje);
        System.out.println("Si no fuiste tú, cambia tu contraseña de inmediato.");
        System.out.println("Correo enviado con éxito.");
        System.out.println();
    }
}
