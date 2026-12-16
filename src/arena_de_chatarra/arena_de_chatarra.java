package arena_de_chatarra;

import java.util.Random;
import java.util.Scanner;

public class arena_de_chatarra {

	public static void main(String[] args) {

		Scanner scan_l = new Scanner(System.in);
		Scanner scan_n = new Scanner(System.in);
		Random rand = new Random();
		
		System.out.println("Que nombre le quieres poner a tu robot?");
		
		String nombreRobot = scan_l.nextLine();
		int hpRobot = 30;
		int ppRobot = 6;
		int eleccion = 0;
		
		int vidaOxido = 36;
		int dañoOxido = rand.nextInt(6) + 5;
		
		mostrarInfo(nombreRobot, hpRobot, ppRobot, vidaOxido);
		eleccion = scan_n.nextInt();
		
		
		//Crear robot custom y pedirle el nombre (30hp 6pp (max))
		//Crear Óxido (36hp)

		//Menu --> Golpe basico / 2pp / -8hp
		//Menu --> Descarga potente / 4pp / -14hp
		//Menu --> Recargar / 0pp / +(3--6)pp
		//Menu --> Reparar / 1pp / +8hp (Vida max = 30)
		//* Si no escoje una opcion correcta o falta energia -> Aviso
		
		//Mientras Oxido este vivo y le toque a el, te quita entre 5 y 10hp
		
		//FUNCION VOID: Para mostrar vida, energia y menu antes de cada turno
		//FUNCION int aplicarDaño que quite daño y con return de vida || int aplicarDaño (int vida, int daño)
		//FUNCION int recuperarVida que regenere vida y con return de vida || int recuperarVida (int vida, int cantidad, int vidaMaxima)
		//FUNCION int recargarEnergia que regenere energia y con return de energia || int recargarEnergia (int energia, int cantidad, int energiaMaxima)
		//FUNCION boolean tieneEnergia que devuelve true si tiene la energia requerida y sino false || boolean tieneEnergia (int energiaDisponible, int coste)
		
		
		scan_l.close();
		scan_n.close();
	}



	
public static void mostrarInfo (String nombreRobot, int vida, int energia, int vidaOxido) {
	
	System.out.println(nombreRobot + "	vida " + vida + "/30	Energía " + energia + "/6	Óxido " + vidaOxido + "/36");
	System.out.println("1. Golpe");
	System.out.println("2. Descarga");
	System.out.println("3. Recargar");
	System.out.println("4. Reparar");
}

public static int aplicarDaño (int vida, int daño) {
		
	return vida;
}
	
public static int recuperarVida (int vida, int cantidad, int vidaMaxima) {
		
	return vida;
}
	
public static int recargarEnergia (int energia, int cantidad, int energiaMaxima) {
		
	return energia;
}
	
public static boolean tieneEnergia (int energiaDisponible, int coste) {

	if (energiaDisponible >= coste) {
		return true;
	} else {
		return false;
	}
		
}

}