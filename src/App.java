public class App {
    public static void main(String[] args) throws Exception {
        int numero, distinto;
        try {
            do {
                System.out.print("Introduzca un número entero: ");
                numero = Integer.parseInt(System.console().readLine());

                System.out.print("Introduzca otro número distinto al interior: ");
                distinto = Integer.parseInt(System.console().readLine());

                if (numero == distinto) {
                    System.out.println("No deben de ser igusles");
                }

            } while (numero == distinto);

            int mayor = Math.max(numero, distinto);
            int menor = Math.min(numero, distinto);

            int i = menor;
            while (i <= mayor) {
                System.out.print(i + " ");
                i += 7;
            }
        } catch (NumberFormatException e) {
            System.out.println("Número mal introducido.");
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error inesperado.");
        }
    }
}