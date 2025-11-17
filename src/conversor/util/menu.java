package conversor.util;

import conversor.api.CurrencyService;
import java.util.Map;
import java.util.Scanner;

public class menu {

    public static void iniciar() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== CONVERSOR DE MOEDAS =====");
            System.out.println("1. BRL → USD");
            System.out.println("2. USD → BRL");
            System.out.println("3. ARS → BRL");
            System.out.println("4. BRL → ARS");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            if (opcao == 5) {
                System.out.println("Encerrando...");
                break;
            }

            System.out.print("Digite o valor: ");
            double valor = scanner.nextDouble();

            try {
                Map<String, Double> ratesBRL = CurrencyService.getRates("BRL");
                Map<String, Double> ratesUSD = CurrencyService.getRates("USD");

                double convertido = 0;

                switch (opcao) {
                    case 1:
                        convertido = valor * ratesBRL.get("USD");
                        break;
                    case 2:
                        convertido = valor * ratesUSD.get("BRL");
                        break;
                    case 3:
                        convertido = valor / ratesBRL.get("ARS");
                        break;
                    case 4:
                        convertido = valor * ratesBRL.get("ARS");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }

                System.out.printf("Valor convertido: %.2f%n", convertido);

            } catch (Exception e) {
                System.out.println("Erro ao obter taxas: " + e.getMessage());
            }
        }
    }
}
