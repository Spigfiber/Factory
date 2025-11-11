package notificaciones;

public class FabricaNotificaciones {

    public static Notificacion crearNotificacion(TipoNotificacion tipo) {
        switch (tipo) {
            case EMAIL:
                return new NotificacionEmail();
            case SMS:
                return new NotificacionSMS();
            case WHATSAPP:
                return new NotificacionWhatsApp();
            default:
                throw new IllegalArgumentException("Tipo de notificación no soportado: " + tipo);
        }
    }

    public static Notificacion crearNotificacion(String tipo) {
        try {
            return crearNotificacion(TipoNotificacion.valueOf(tipo.toUpperCase()));
        } catch (Exception e) {
            throw new IllegalArgumentException("Tipo inválido: " + tipo, e);
        }
    }
}
