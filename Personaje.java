public class Personaje {
    String nombre;
    String nombre_HeroeVillano;
    int edad;
    String clasificacion;
    String don;
    public void mostrarInfo(){
        System.out.println("Nombre "+nombre);
        System.out.println("Nombre de herore/villano "+nombre_HeroeVillano);
        System.out.println("Edad "+edad);
        System.out.println("Clasificacion "+clasificacion);
    }
    public void mostrarpoder(){
        System.out.println(nombre_HeroeVillano+ " su habilidad es "+don);
        System.out.println("---------------------");
    }
    

}
