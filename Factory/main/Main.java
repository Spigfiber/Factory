package main;

import notificaciones.*;

public class Main {
    public static void main(String[] args) {

        // Crear las notificaciones usando la fábrica
        Notificacion email = FabricaNotificaciones.crearNotificacion(TipoNotificacion.EMAIL);
        Notificacion sms = FabricaNotificaciones.crearNotificacion(TipoNotificacion.SMS);
        Notificacion whatsapp = FabricaNotificaciones.crearNotificacion(TipoNotificacion.WHATSAPP);

        // Mensajes 
        email.enviar("usuario@ejemplo.com",
                "Tu cuenta fue accedida desde un dispositivo llamado: sakjbdsaDSAHASDJ.");
        sms.enviar("+573001234567",
                "Su factura de internet vence hoy.");
        whatsapp.enviar("+5732023005527",
                "Tu amigo cambió su foto de perfil otra vez.");
    }
}
