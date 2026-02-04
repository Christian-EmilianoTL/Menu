import java.util.Scanner; 
public class Menu {
    public static void main (String [] args){
        Scanner ingreso = new Scanner(System.in); 
     char opc; 
     double base, altura, lado, area, basemenor, basemayor; 
     do{
     System.out.println("Bienvenido al menú, dime que quieres realizar: \n 1. Area de Triangulo \n 2.Area de cuadrado \n 3.Area de trapecio \n S. Para Salir");  
        opc = ingreso.next().charAt(0); 
        switch (opc){
            
        case '1': 
        System.out.println("Dime la base del triangulo:");
        base = ingreso.nextDouble(); 
        System.out.println("Dime su altura: ");
        altura = ingreso.nextDouble(); 
        area = (base * altura) / 2; 
        System.out.println("Su area es:"+area);
        break;
        case '2': 
        System.out.println("Dime el lado del cuadrado:");
        lado = ingreso.nextDouble();  
        area = (lado * lado); 
        System.out.println("Su area es:"+area);
        break;
        case '3':
             System.out.print("Ingrese la base mayor: ");
         basemayor = ingreso.nextDouble();

        System.out.print("Ingrese la base menor: ");
         basemenor = ingreso.nextDouble();

        System.out.print("Ingrese la altura: ");
         altura = ingreso.nextDouble();

         area = ((basemayor + basemenor) * altura) / 2;
         System.out.println("Su area es:"+area);
            break; 
            case 's':
                case 'S': 
                System.out.println("Hasta luego");
                break; 
        default: 
        System.out.println("Opcion invalida");
            }
        }while (opc != 's' && opc != 'S');
    }
}
