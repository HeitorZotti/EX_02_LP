package geometria;
import java.util.Scanner;
public class Calculadora {
	private double lado;
	private double base;
	private double altura;
	private double raio;
	private int opcao;
	
	public void menu() {
		System.out.println("1 - Calcular Área do Quadrado\n"
				+ "2 - Calcular Área do Retângulo\n"
				+ "3 - Calcular Área do Círculo\n"
				+ "4 - Sair");
	}
	
	public void executar() {
		Scanner ler = new Scanner(System.in);

		opcao = ler.nextInt();

		switch(opcao) {

        case 1:
            System.out.print("Digite o lado do quadrado: ");
            lado = ler.nextDouble();

            double areaQuadrado = lado * lado;

            System.out.printf("Área do Quadrado: %.2f\n", areaQuadrado);
            break;

        case 2:
            System.out.print("Digite a base do retângulo: ");
            base = ler.nextDouble();

            System.out.print("Digite a altura do retângulo: ");
            altura = ler.nextDouble();

            double areaRetangulo = base * altura;

            System.out.printf("Área do Retângulo: %.2f\n", areaRetangulo);
            break;

        case 3:
            System.out.print("Digite o raio do círculo: ");
            raio = ler.nextDouble();

            double areaCirculo = 3.14 * (raio * raio);

            System.out.printf("Área do Círculo: %.2f\n", areaCirculo);
            break;

        case 4:
            System.out.println("Encerrando o programa...");
            break;

        default:
            System.out.println("Opção inválida!");
    }

    ler.close();
	}
}