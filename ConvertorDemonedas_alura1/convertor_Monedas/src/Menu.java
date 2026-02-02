import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Scanner;

public class Menu {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        ConsultaMonedas consulta = new ConsultaMonedas();
        GeneradorDeArchivos generador = new GeneradorDeArchivos();

        while (opcion != 7) {
            System.out.println("""
                ---------------------------------------------
                ¡Bienvenido/a al convertor de monedas! :D
                1. Dolares ==> Guaranies
                2. Guaranies ==> Dolares
                3. Dolares ==> Pesos Argentinos
                4. Pesos Argentinos ==> Dolares
                7. Salir
                ---------------------------------------------
                """);

            opcion = scanner.nextInt();
            if (opcion == 7) break;

            System.out.println("Ingrese el monto:");
            double monto = scanner.nextDouble();

            try {
                Monedas datos = consulta.buscaMonedas("USD");
                double resultado = 0;
                String origen = "", destino = "";

                switch (opcion) {
                    case 1 -> {
                        origen = "USD"; destino = "PYG";
                        resultado = monto * datos.conversion_rates().get("PYG");
                    }
                    case 2 -> {
                        origen = "PYG"; destino = "USD";
                        resultado = monto / datos.conversion_rates().get("PYG");
                    }
                    case 3 -> {
                        origen = "USD"; destino = "ARS";
                        resultado = monto * datos.conversion_rates().get("ARS");
                    }
                    case 4 -> {
                        origen = "ARS"; destino = "USD";
                        resultado = monto / datos.conversion_rates().get("ARS");
                    }
                    // Agrega aquí los casos 5 y 6 siguiendo el mismo patrón
                }

                System.out.printf("Resultado: %.2f %s%n", resultado, destino);

                // CREAMOS EL REGISTRO Y GUARDAMOS
                RegistroConversion registro = new RegistroConversion(
                        origen, destino, monto, resultado, LocalDateTime.now().toString()
                );
                generador.guardarjson(registro);
                System.out.println("Conversión guardada en JSON.");

            } catch (IOException e) {
                System.out.println("Error al guardar el archivo: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Error en la consulta: " + e.getMessage());
            }
        }
        System.out.println("Programa finalizado.");
    }
}
