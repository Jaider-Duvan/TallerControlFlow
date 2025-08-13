package claseMiercoles;

import java.util.Scanner;

public class TallerControlFlow {
    public static void main(String[] args) {
        FacturaSupermercado();
        Veterinaria();
        Parqueadero();
        TiendaRopa();
    }

        public static void FacturaSupermercado(){
            Scanner scanner = new Scanner(System.in);
            System.out.println("Ingrese el total de la compra: ");
            double total = scanner.nextDouble();
            System.out.println("Ingrese el total de productos: ");
            double productos = scanner.nextDouble();
            System.out.println("¿Tiene membresia?  (True - False): ");
            boolean membresia = scanner.nextBoolean();

            if(membresia){
                if (productos>=10){
                    double totalFactura = total - (total * 0.15);
                    System.out.println("El total a pagar en la factura es: "+ totalFactura);
                }else {
                    double totalFactura = total - (total * 0.10);
                    System.out.println("El total a pagar en la factura es: "+ totalFactura);
                }
            }else{
                if (productos>=10){
                    double totalFactura = total - (total * 0.05);
                    System.out.println("El total a pagar en la factura es: "+ totalFactura);
                }else {
                    System.out.println("El total a pagar en la factura es: "+ total);
                }
            }
        }

    public static void Veterinaria(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tipo de animal (Perro - Gato - Ave - Otro): ");
        String tipoAnimal = scanner.nextLine();
        System.out.println("Ingrese la edad de su mascota: ");
        int edad = scanner.nextInt();

        switch (tipoAnimal){
            case "perro", "gato":
                if (edad>5){
                    System.out.println("Se recomienda una vacunacion adicional ");
                }
               System.out.println("El veterinario asignado es: Juan");
                break;
            case "ave":
                System.out.println("El veterinario asignado es: Pedro");
                break;
            default:
                System.out.println("Un momento en fila");
        }

    }

    public static void Parqueadero(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tipo de vehiculo (carro - moto - bicicleta): ");
        String tipovehiculo = scanner.nextLine();
        System.out.println("Ingrese la hora de llegada : (1-24) ");
        int hora = scanner.nextInt();

        double tarifaBase = 0;

        switch (tipovehiculo) {
            case "carro":
                tarifaBase = 5000;
                break;
            case "moto":
                tarifaBase = 3000;
                break;
            case "bicicleta":
                tarifaBase = 2000;
                break;
            default:
                System.out.println("Tipo de vehículo no válido.");
                return;
        }
        if (hora > 20) {
            tarifaBase += tarifaBase * 0.20;
        }

        System.out.println("El costo total del parqueo es: $" + tarifaBase);





    }
    public static void TiendaRopa(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tipo de prenda (pantalon - camisa - chaqueta): ");
        String tipoprenda = scanner.nextLine();
        System.out.println("Ingrese la cantidad ");
        int cantidad = scanner.nextInt();

        double precioBase = 0;

        switch (tipoprenda) {
            case "pantalon":
                precioBase = 80000 * cantidad;
                break;
            case "camisa":
                precioBase = 33000 * cantidad;
                break;
            case "chaqueta":
                precioBase = 250000 * cantidad;
                break;
            default:
                System.out.println("Tipo de prenda no válida.");
                break;
        }
        if (cantidad > 5) {
            precioBase -= precioBase * 0.15;
        }

        System.out.println("El costo total de las prendas es: $" + precioBase);


    }

}
