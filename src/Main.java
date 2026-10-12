public class Main {
    public static void main(String[] args){
        //Obtenemos el gestor (por ejemplo, pantalla de inicio)
        GestorTema vistaInicio = GestorTema.getGestorTema();
        System.out.println("Tema actual de inicio: " +vistaInicio.obtenerTema());// Va a imprimir CLARO
        //El usuario entra a configuración y cambia el tema a OSCURO
        System.out.println("\nCambiando el tema...");
        GestorTema config = GestorTema.getGestorTema();
        config.cambiarTema("OSCURO");
        //El usuario comprueba si se actualizó el tema
        GestorTema vistaPerfil = GestorTema.getGestorTema();
        System.out.println("Tema actual en Perfil: " +vistaPerfil.obtenerTema());
        //Verificamos que etse aplicado el Patrón Singletron
        System.out.println("\nVerificando el Partón Singleton: ");
        System.out.println("¿Todas las vistas comparten la misma instancia?: " +(vistaInicio == config && config == vistaPerfil));//Imprime: true (Sino se cumple el Patrón y existen más de una instancia, devuelve false)
    }
}
