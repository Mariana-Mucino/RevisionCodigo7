import java.util.HashMap;//Se importa el scanner
import java.util.Scanner; //Se importa el HashMap

/*Se solicita que se ingrese un país y se responderá con la capital, si el paí y si capital no están registrados 
 se muestra un mensaje para introducir el nuevo dato y queda registrado,
  se termina el ciclo cuando al preguntar el país la respuesta sea salir*/

public class Codigo7 {//Se elimina el acento del nombre de clase
	
	public static void main(String[] args) {
    Scanner s = new Scanner(System.in);//Se indica que se va a escanear

    HashMap<String, String> capital = new HashMap<>(); //Se corrigen los valores del HashMap y capital

    capital.put("Canadá", "Ottawa"); //Se corrige Ottawa
    capital.put("Estados Unidos", "Washington DC");
    capital.put("México", "Ciudad de México"); //Se corrige a Ciudad de México
    capital.put("Belice", "Belmopán");
    capital.put("Costa Rica", "San José"); //Se corrige la R
    capital.put("El Salvador", "San Salvador");//Se agrega la capital
    capital.put("Guatemala", "Ciudad de Guatemala");
    capital.put("Honduras", "Tegucigalpa");
    capital.put("Nicaragua", "Managua");
    capital.put("Panamá", "Panamá");
   
    String c = "";//Se corrige el tipo de dato

    do {
      System.out.print("Escribe el nombre de un país y te diré su capital: ");//Se corrige el system.in por system.out
      c = s.nextLine();//Se corrige el tipo de dato 
      
      if (!c.equals("salir")) {
        if (capital.containsKey(c)) { //Se corrige ca por capital y Value por Key
          System.out.print("La capital de " + c);//Se agrega el out 
          System.out.println(" es " + capital.get(c));//Se cambia put por get y ca por capital
        } else {
          System.out.print("No conozco la respuesta ");
          System.out.print("¿cuál es la capital de " + c + "?: ");
          String ca = s.nextLine();
          capital.put(c, ca); //Se corrige ca
          System.out.println("Gracias por enseñarme nuevas capitales");
        }
      }
    } while (!c.equals("salir")); //Se corrige el while y se cierra el paréntesis
    
    s.close();//Se cierra el scanner
  }

}