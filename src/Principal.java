import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        ConsultaMoneda consultar = new ConsultaMoneda();
        Scanner scanner = new Scanner(System.in);

        double cantidad = 0;
        double tipoDeCambio = 0;
        String monedaBase = "";
        String monedaObjetivo = "";

        while(true){

            System.out.println("BIENVENIDO AL CONVERSOR DE MONEDAS " + "\n");
            System.out.println("1.- Convertir dolar a pesos argentinos");
            System.out.println("2.- Convertir pesos argentinos a dolar");
            System.out.println("3.- Convertir dolar a real brasileño");
            System.out.println("4.- Convertir real brasileño a dolar");
            System.out.println("5.- Convertir dolar a pesos colombianos");
            System.out.println("6.- Convertir pesos colombianos a dolar");
            System.out.println("7.- Salir del conversor" + "\n");
            System.out.println("Elige una opcion valida: ");

            int opcion = scanner.nextInt();
            try {
                if (opcion == 7) {
                    System.out.println("Saliendo...");
                    break; //
                }

                // Solicitar al usuario la cantidad de dinero para convertir
                if (opcion >= 1 && opcion <= 6) {
                    System.out.print("Introduce la cantidad a convertir: ");
                    cantidad = scanner.nextDouble();
                } else {
                    System.out.println("Opción no valida");
                }
            }catch (InputMismatchException e){
                System.out.println("Entrada no válida. Por favor, ingresa un número.");
                scanner.nextLine();
            }


            switch (opcion){

                case 1:
                    // Dólar a Peso Argentino
                    tipoDeCambio = obtenerTipoDeCambio(consultar, "USD", "ARS");
                    monedaBase = "USD";
                    monedaObjetivo = "ARS";
                    break;
                case 2:
                    // Peso Argentino a Dólar
                    tipoDeCambio = obtenerTipoDeCambio(consultar, "ARS", "USD");
                    monedaBase = "ARS";
                    monedaObjetivo = "USD";
                    break;
                case 3:
                    // Dólar a Real Brasileño
                    tipoDeCambio = obtenerTipoDeCambio(consultar, "USD", "BRL");
                    monedaBase = "USD";
                    monedaObjetivo = "BRL";
                    break;
                case 4:
                    // Real Brasileño a Dólar
                    tipoDeCambio = obtenerTipoDeCambio(consultar, "BRL", "USD");
                    monedaBase = "BRL";
                    monedaObjetivo = "USD";
                    break;
                case 5:
                    tipoDeCambio = obtenerTipoDeCambio(consultar, "USD", "COP");
                    monedaBase = "USD";
                    monedaObjetivo = "COP";
                    break;
                case 6:
                    tipoDeCambio = obtenerTipoDeCambio(consultar, "COP", "USD");
                    monedaBase = "COP";
                    monedaObjetivo = "USD";
                    break;
            }

            // Mostrar el resultado de la conversión
            if (tipoDeCambio != 0) {
                double resultado = cantidad * tipoDeCambio;
                System.out.printf("%.2f %s = %.2f %s\n", cantidad, monedaBase, resultado, monedaObjetivo + "\n");
            } else {
                System.out.println("Hubo un error al obtener el tipo de cambio.");
            }
        }

        scanner.close();

    }

    // Método para obtener el tipo de cambio entre dos monedas
    private static double obtenerTipoDeCambio(ConsultaMoneda consulta, String base_code, String target_code) {
        // Consultar la moneda base con la API
        ValoresMonedas monedas = consulta.buscaMoneda(base_code);

        // Verificar que la respuesta sea exitosa y que contenga el tipo de cambio necesario
        if (monedas != null && monedas.getResult().equals("success")) {
            // Devolver el tipo de cambio entre la moneda base y la moneda objetivo
            return monedas.getConversionRates().getOrDefault(target_code, 0.0);
        }
        return 0;
    }


}
