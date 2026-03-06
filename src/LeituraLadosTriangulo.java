import java.util.Scanner;

public class LeituraLadosTriangulo {
    static void main() {

        //Declaração do tipo dos lados
        double ladoA, ladoB, ladoC, ladoD, ladoE, ladoF, p, areaTriangulo1, areaTriangulo2;
        String maior;

        // Chamada da entrada de dados

        Scanner scanner = new Scanner(System.in);

        // Entrada de dadps primerio triangulo

        System.out.println("Lados do primerio triângulo");

        System.out.print("Digite o valor do lado A: ");
        ladoA = scanner.nextDouble();
        System.out.print("Digite o valor do lado B: ");
        ladoB = scanner.nextDouble();
        System.out.print("Digite o valor do lado C: ");
        ladoC = scanner.nextDouble();

        // Entrada de dadps segundo triangulo

        System.out.println("Lados do segundo triângulo");

        System.out.print("Digite o valor do lado A: ");
        ladoD = scanner.nextDouble();
        System.out.print("Digite o valor do lado B: ");
        ladoE = scanner.nextDouble();
        System.out.print("Digite o valor do lado C: ");
        ladoF = scanner.nextDouble();

        // Fechamento do metodo Scanner

        scanner.close();

        // Calculos triangulo 1

        p = (ladoA + ladoB + ladoC) / 2;

        areaTriangulo1 = Math.sqrt(p * (p - ladoA) * (p - ladoB) * (p - ladoC));

        // Calculos triangulo 2

        p = (ladoD + ladoE + ladoF) / 2;

        areaTriangulo2 = Math.sqrt(p * (p - ladoD) * (p - ladoE) * (p - ladoF));

        // Comparação de dados

        if (areaTriangulo1 > areaTriangulo2) {
            maior = "O primero triangulo é maior";
        }
        else if (areaTriangulo1 < areaTriangulo2) {
            maior = "O segundo triangulo é maior";
        }
        else {
            maior = "Os dois triangulos tem a mesma dimensão";
        }

        // Saida de dados

        System.out.printf("A área do primeiro triângulo é %.4f%n", areaTriangulo1);
        System.out.printf("A área do primeiro triângulo é %.4f%n", areaTriangulo2);
        System.out.println(maior);

    }
}
