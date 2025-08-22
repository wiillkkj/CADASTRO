import java.util.ArrayList;
import java.util.Scanner;

class Usuario {
private String nome;
private int idade;
private String sexo;
private String cidade;

public  Usuario( String nome, int idade, String sexo, String cidade) {
 this.nome = nome;
 this.idade = idade;
 this.sexo = sexo;
 this.cidade = cidade;
}

        }

// Classe que representa um Evento
class Evento {
    private String nome;
    private String endereco;
    private String data;
    private String horario;
    private String categoria;
    private String descricao;

    public Evento(String nome, String endereco, String data, String horario, String categoria, String descricao ) {
        this.nome = nome;
        this.endereco = endereco;
        this.data = data;
        this.horario = horario;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getData() {
        return data;
    }

    public String getHorario() {
        return horario;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    @Override
    public String toString() {
        return "Evento: " + nome + "\nEndereço: " + endereco + "\nData: " + data + "\nHorário: " + horario  + "\nCategoria: " + categoria + "\nDescrição: " + descricao;
    }
}

// Classe que gerencia os eventos
class SistemaEventos {
    private ArrayList<Evento> eventos;

    public SistemaEventos() {
        eventos = new ArrayList<>();
    }

    public void cadastrarEvento(String nome, String endereco, String data, String horario, String categoria, String descricao) {
        Evento evento = new Evento(nome, endereco, data, horario, categoria, descricao);
        eventos.add(evento);
        System.out.println("Evento cadastrado com sucesso!");
    }

    public void listarEventos() {

        if (eventos.isEmpty()) {
            System.out.println();
            System.out.println("Nenhum evento cadastrado.");
        } else {
            System.out.println("\n--- Lista de Eventos ---");
            for (Evento e : eventos) {
                System.out.println();
                System.out.println(e);
                System.out.println("--------------------");
            }
        }
    }

    public void notificarEventos() {
        if (eventos.isEmpty()) {
            System.out.println();
            System.out.println("Nenhum evento para notificar.");
        } else {
            System.out.println("\n--- Notificações de Eventos ---");
            for (Evento e : eventos) {
                System.out.println("Lembrete: Evento '" + e.getNome() + " no local '" + e.getEndereco() + " acontecerá em '" + e.getData() + " no horário '" + e.getHorario() + " categoria '" + e.getCategoria() );
            }
        }
    }
}

// Classe principal
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SistemaEventos sistema = new SistemaEventos();

        int opcao = 0;
        do {
            System.out.println("\nSistema de Eventos");
            System.out.println("1 - Cadastrar evento");
            System.out.println("2 - Listar eventos");
            System.out.println("3 - Notificar eventos");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 1:
                    System.out.print("Nome do evento: ");
                    String nome = scanner.nextLine();
                    
                    System.out.print("Endereço do evento: ");
                    String endereco = scanner.nextLine();

                    System.out.print("Data do evento (dd/mm/aaaa): ");
                    String data = scanner.nextLine();
                    
                    System.out.print("horario do evento: ");
                    String horario = scanner.nextLine();
                    
                    System.out.print("Categoria do evento: ");
                    String categoria = scanner.nextLine();
                    
                    System.out.print("Descrição do evento: ");
                    String descricao = scanner.nextLine();
                   
                    sistema.cadastrarEvento(nome, endereco, data, horario, categoria, descricao);
                    break;
                case 2:
                    sistema.listarEventos();
                    break;
                case 3:
                    sistema.notificarEventos();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}