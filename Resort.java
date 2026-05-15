import java.util.Scanner;

public class Resort {

    public static void main(String[] args) {
        int categoria = 0;
        double valor = 0;
        double valorTotal = 0;
        String classificacao = "";
        String situacao = "";

        Scanner entrada = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = entrada.nextInt();
        System.out.print("Digite a quantidade de diárias: ");
        int diarias = entrada.nextInt();

        if (idade >= 0 && idade <= 10) {
            valor = 500.12;
            categoria = 1;
        } else if (idade >= 11 && idade <= 59) {
            valor = 1000.14;
            categoria = 2;
        } else if (idade >= 60) {
            valor = 700.25;
            categoria = 3;

        } else {
            categoria = 0;

        }
        valorTotal = diarias * valor;

        switch (categoria) {
            case 1:
                classificacao = "crianças";
                break;
            case 2:
                classificacao = "adultos";
                break;
            case 3:
                classificacao = "Idosos";
                break;
            default:
                classificacao = "Desconhecido";
        }
        if (valor > 3000) {
            situacao = "Cliente fiel";

        } else if (valor == 0) {
            situacao = "Desconhecido";
        } else {
            situacao = "Evoluir na fidelidade";
        }

        System.out.print("Idade: " + idade + " | categoria: " + categoria + " | classificacao: " + classificacao + " | valorTotal: " + valorTotal + " | situacao: " + situacao);

        entrada.close();

    }
}
