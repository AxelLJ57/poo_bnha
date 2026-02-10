public class Main {
    public static void main(String[] args) {
        Personaje deku=new Personaje();
        deku.nombre="Izuku Midoriya";
        deku.nombre_HeroeVillano="Deku";
        deku.edad=16;
        deku.clasificacion="Heroe";
        deku.don="One for all";
        deku.mostrarInfo();
        deku.mostrarpoder();

        Personaje ochako=new Personaje();
        ochako.nombre="Ochako Uraraka";
        ochako.nombre_HeroeVillano="Uravity";
        deku.edad=15;
        deku.clasificacion="Heroe";
        deku.don="Gravedad cero";
        deku.mostrarInfo();
        deku.mostrarpoder();
    }
}
