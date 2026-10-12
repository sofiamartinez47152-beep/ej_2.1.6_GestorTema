public class GestorTema {
    //Atributo estático privado que almacena la única instancia
    private static GestorTema instanciaUnica;
    //Atributo de estado
    private String temaActual;
    //Constructor privado para evitar que usen 'new GestorTema()' afuera
    private GestorTema(){
        this.temaActual = "CLARO"; //Tema por defecto
        System.out.println("\nGestor de Temas inicializado. Tema por defecto: CLARO");
    }
    //Metodo estático de acceso público
    public static GestorTema getGestorTema(){
        //Si la instancia es nula, quiere decir que nadie la creó todavía
        if(instanciaUnica == null){
            //Se cre por primera vez
            instanciaUnica = new GestorTema();
        }
        //Devolvemos la instancia que se creó recientemente o que ya estaba creada antes
        return instanciaUnica;
    }
    //Metodo para permitir cambiar el tema activo
    public void cambiarTema(String nuevoTema){
        this.temaActual = nuevoTema;
        System.out.println("\n¡Tema cambiado con éxito a: " +this.temaActual+ "!");
    }
    //Metodo para consultar su valor desde cualquier vista o componente visual
    public String obtenerTema(){
        return this.temaActual;
    }
}
