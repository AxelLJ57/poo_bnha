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
        ochako.edad=15;
        ochako.clasificacion="Heroe";
        ochako.don="Gravedad cero";
        ochako.mostrarInfo();
        ochako.mostrarpoder();
    }
}
