import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opc;
        do {
            System.out.println("0 Sair  1..10 Exercícios");
            System.out.print("Opção: ");
            opc = sc.nextInt();
            switch (opc) {
                case 0 -> System.out.println("Tchau!");
                case 1 -> { // Par ou ímpar
                    System.out.print("Número: ");
                    int n = sc.nextInt();
                    System.out.println(n % 2 == 0 ? "PAR" : "ÍMPAR");
                }
                case 2 -> { // Maior de dois
                    System.out.print("A: "); int a = sc.nextInt();
                    System.out.print("B: "); int b = sc.nextInt();
                    System.out.println(a == b ? "Iguais" : "Maior: " + Math.max(a, b));
                }
                case 3 -> { // Calculadora
                    System.out.println("1+ 2- 3* 4/");
                    System.out.print("Opção: "); int o = sc.nextInt();
                    System.out.print("X: "); double x = sc.nextDouble();
                    System.out.print("Y: "); double y = sc.nextDouble();
                    switch (o) {
                        case 1 -> System.out.println("= " + (x + y));
                        case 2 -> System.out.println("= " + (x - y));
                        case 3 -> System.out.println("= " + (x * y));
                        case 4 -> System.out.println(y == 0 ? "Erro: divisão por zero" : "= " + (x / y));
                        default -> System.out.println("Opção inválida");
                    }
                }
                case 4 -> { // Validação nota 0..100
                    int nota;
                    do {
                        System.out.print("Nota (0-100): ");
                        nota = sc.nextInt();
                    } while (nota < 0 || nota > 100);
                    System.out.println("Nota válida: " + nota);
                }
                case 5 -> { // Sentinela até 0 (maior e menor)
                    System.out.println("Digite números (0 para parar):");
                    Integer maior = null, menor = null;
                    while (true) {
                        int v = sc.nextInt();
                        if (v == 0) break;
                        if (maior == null || v > maior) maior = v;
                        if (menor == null || v < menor) menor = v;
                    }
                    if (maior == null) System.out.println("Nenhum número lido.");
                    else {
                        System.out.println("Maior: " + maior);
                        System.out.println("Menor: " + menor);
                    }
                }
                case 6 -> { // Simulador de caixa
                    double saldo = 1000.0;
                    int op;
                    do {
                        System.out.println("1 Depositar 2 Sacar 3 Ver saldo 4 Sair");
                        op = sc.nextInt();
                        if (op == 1) {
                            System.out.print("Valor: "); double d = sc.nextDouble();
                            if (d > 0) saldo += d; else System.out.println("Depósito inválido");
                        } else if (op == 2) {
                            System.out.print("Valor: "); double s = sc.nextDouble();
                            if (s > 0 && s <= saldo) saldo -= s; else System.out.println("Saque inválido");
                        } else if (op == 3) {
                            System.out.printf("Saldo: R$ %.2f%n", saldo);
                        }
                    } while (op != 4);
                    System.out.printf("Saldo final: R$ %.2f%n", saldo);
                }
                case 7 -> { // Desconto por categoria
                    System.out.print("Valor da compra: "); double valor = sc.nextDouble();
                    System.out.print("Categoria (1,2,3): "); int cat = sc.nextInt();
                    double pct = switch (cat) {
                        case 1 -> 0.05;
                        case 2 -> 0.10;
                        case 3 -> 0.15;
                        default -> -1.0;
                    };
                    if (pct < 0) System.out.println("Categoria inválida");
                    else {
                        double desc = valor * pct;
                        System.out.printf("Desconto: R$ %.2f%nTotal: R$ %.2f%n", desc, valor - desc);
                    }
                }
                case 8 -> { // Contagem de 10 valores
                    int pos = 0, neg = 0, z = 0;
                    System.out.println("Digite 10 inteiros:");
                    for (int i = 0; i < 10; i++) {
                        int v = sc.nextInt();
                        if (v > 0) pos++; else if (v < 0) neg++; else z++;
                    }
                    System.out.println("Positivos: " + pos + " Negativos: " + neg + " Zeros: " + z);
                }
                case 9 -> { // Soma 1..N
                    System.out.print("N: "); int N = sc.nextInt();
                    long soma = 0;
                    for (int i = 1; i <= N; i++) soma += i;
                    System.out.println("Soma = " + soma);
                }
                case 10 -> { // Contagem regressiva e soma
                    System.out.print("N (>0): "); int N = sc.nextInt();
                    long soma = 0;
                    for (int i = N; i >= 1; i--) {
                        System.out.print(i + (i > 1 ? " " : ""));
                        soma += i;
                    }
                    System.out.println("\nSoma = " + soma);
                }
                default -> System.out.println("Opção inválida");
            }
            System.out.println();
        } while (opc != 0);
        sc.close();
    }
}
