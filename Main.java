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

        Personaje shigaraki=new Personaje();
        shigaraki.nombre="Shigaraki Tomure";
        shigaraki.nombre_HeroeVillano="Shigaraki";
        shigaraki.edad=21;
        shigaraki.clasificacion="Villano";
        shigaraki.don="Deterioro";
        shigaraki.mostrarInfo();
        shigaraki.mostrarpoder();

        Personaje toga=new Personaje();
        toga.nombre="Himiko Toga";
        toga.nombre_HeroeVillano="Himiko Toga";
        toga.edad=17;
        toga.clasificacion="Villano";
        toga.don="Transformacion";
        toga.mostrarInfo();
        toga.mostrarpoder();
    }
}
