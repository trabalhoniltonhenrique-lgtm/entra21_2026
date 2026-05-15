import java.util.ArrayList;
import java.util.Scanner;

public class SistemaEvento {

    private static ArrayList<Participante> participantes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int opcao = 0;

        while (opcao != 6) {
            exibirMenu();
            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1:
                    cadastrarParticipante();
                    break;
                case 2:
                    listarParticipantes();
                    break;
                case 3:
                    buscarParticipantePorCpf();
                    break;
                case 4:
                    removerParticipantePorNome();
                    break;
                case 5:
                    exibirEstatisticas();
                    break;
                case 6:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n===== GERENCIAMENTO DE PARTICIPANTES =====");
        System.out.println("1. Cadastrar participante");
        System.out.println("2. Listar participantes");
        System.out.println("3. Buscar participante por CPF");
        System.out.println("4. Remover participante");
        System.out.println("5. Exibir estatísticas");
        System.out.println("6. Sair do sistema");
    }

    private static void cadastrarParticipante() {
        String nome = lerTexto("Nome: ");
    
        // Coleta e valida o CPF — garante unicidade
        String cpf = lerTexto("CPF (somente números): ");
        while (!cpfValido(cpf)) {
            System.out.println("CPF inválido. Digite exatamente 11 números, sem pontos ou traços.");
            cpf = lerTexto("CPF (somente números): ");
        }
    
        // Verifica duplicidade apenas pelo CPF
        if (indicePorCpf(cpf) != -1) {
            System.out.println("Já existe um participante com esse CPF.");
            return;
        }
    
        int idade = lerInteiro("Idade: ");
        while (idade < 0) {
            System.out.println("Idade inválida. Digite um valor maior ou igual a 0.");
            idade = lerInteiro("Idade: ");
        }
    
        String email = lerTexto("Email: ");
        while (!emailValido(email)) {
            System.out.println("Email inválido. Exemplo: nome@dominio.com");
            email = lerTexto("Email: ");
        }
    
        participantes.add(new Participante(nome, cpf, idade, email));
        System.out.println("Participante cadastrado com sucesso!");
    }

    private static void listarParticipantes() {
        if (participantes.isEmpty()) {
            System.out.println("Nenhum participante cadastrado.");
            return;
        }

        System.out.println("\n--- LISTA DE PARTICIPANTES ---");

        // Estrutura de repetição: for — percorre a coleção
        for (int i = 0; i < participantes.size(); i++) {
            System.out.println((i + 1) + ") " + participantes.get(i));
        }
    }

    // Busca por CPF em vez de nome — CPF é único por participante
    private static void buscarParticipantePorCpf() {
        String cpfBusca = lerTexto("CPF para buscar (somente números): ");
        int indice = indicePorCpf(cpfBusca);

        // Estrutura de controle: if/else
        if (indice != -1) {
            System.out.println("Participante encontrado:");
            System.out.println(participantes.get(indice));
        } else {
            System.out.println("Participante não encontrado.");
        }
    }

    private static void removerParticipantePorNome() {
        String nomeRemover = lerTexto("Nome para remover: ");
        int indice = indicePorNome(nomeRemover);

        if (indice != -1) {
            participantes.remove(indice);
            System.out.println("Participante removido com sucesso!");
        } else {
            System.out.println("Participante não encontrado.");
        }
    }

    private static void exibirEstatisticas() {
        if (participantes.isEmpty()) {
            System.out.println("Nenhum participante para gerar estatísticas.");
            return;
        }

        int total = participantes.size();
        int somaIdades = 0;
        int jovens = 0;
        int adultos = 0;
        int idosos = 0;

        // Estrutura de repetição: for + if/else com operadores relacionais e lógicos
        for (int i = 0; i < participantes.size(); i++) {
            int idade = participantes.get(i).getIdade();
            somaIdades += idade;

            if (idade >= 0 && idade <= 17) {
                jovens++;
            } else if (idade >= 18 && idade <= 59) {
                adultos++;
            } else {
                idosos++;
            }
        }

        // Operador aritmético: divisão para calcular média (double)
        double media = (double) somaIdades / total;

        System.out.println("\n=== ESTATÍSTICAS ===");
        System.out.println("Total de participantes: " + total);
        System.out.printf("Média de idade: %.2f%n", media);
        System.out.println("Jovens  (0–17):  " + jovens);
        System.out.println("Adultos (18–59): " + adultos);
        System.out.println("Idosos  (60+):   " + idosos);
    }

    // Retorna índice pelo nome ou -1 se não encontrado
    private static int indicePorNome(String nome) {
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getNome().equalsIgnoreCase(nome)) {
                return i;
            }
        }
        return -1;
    }

    // Retorna índice pelo CPF ou -1 se não encontrado
    private static int indicePorCpf(String cpf) {
        for (int i = 0; i < participantes.size(); i++) {
            if (participantes.get(i).getCpf().equals(cpf)) {
                return i;
            }
        }
        return -1;
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            try {
                System.out.print(mensagem);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        String texto = scanner.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.println("Campo não pode ser vazio.");
            System.out.print(mensagem);
            texto = scanner.nextLine().trim();
        }
        return texto;
    }

    private static boolean emailValido(String email) {
        return email.contains("@") && email.contains(".") && email.length() > 5;
    }

    // CPF válido: exatamente 11 dígitos numéricos
    private static boolean cpfValido(String cpf) {
        return cpf.matches("\\d{11}");
    }

    // Variáveis e tipos de dados: String e int
    static class Participante {

        private String nome;
        private String cpf;
        private int idade;
        private String email;

        public Participante(String nome, String cpf, int idade, String email) {
            this.nome = nome;
            this.cpf = cpf;
            this.idade = idade;
            this.email = email;
        }

        public String getNome() {
            return nome;
        }

        public String getCpf() {
            return cpf;
        }

        public int getIdade() {
            return idade;
        }

        public String getEmail() {
            return email;
        }

        @Override
        public String toString() {
            return "Nome: " + nome + " | CPF: " + cpf + " | Idade: " + idade + " | Email: " + email;
        }
    }
}