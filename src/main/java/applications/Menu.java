package applications;

import entities.classes.*;
import entities.enums.AdicionarCarrinho;
import entities.enums.Cadastro;
import entities.enums.Pagamento;
import entities.enums.RespostasMenu;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public final class Menu {
    Scanner sc = new Scanner(System.in);
    Cardapio cardapio= new Cardapio();
    Carrinho carrinho= new Carrinho();

    // Tela de login
    public void Login() throws SQLException {
        char resp;
        do {
            System.out.println(
                    "================================="+
                            "\n[1]- Fazer login"+
                            "\n[2]- Cadastrar-se"+
                            "\n================================="
            );
            resp= sc.next().charAt(0);
            sc.nextLine(); // Limpar buffer

            if (resp!= '1' && resp!='2') {
                System.out.println(RespostasMenu.RESPOSTA_INVALIDA);
            }
        } while  (resp != '1' && resp!='2');

        if (resp == '1') {
            System.out.println("Email: ");
            String email = sc.nextLine();
            System.out.println("Senha: ");
            String senha = sc.nextLine();
            Cliente user = new Cliente(email, senha);

            if (!user.validarLogin()) {
                System.out.println(Cadastro.LOGIN_INVALIDO);
            } else {
                System.out.println(Cadastro.ENTRANDO_NO_SISTEMA);
                menuOpcoes();
            }
        }
        else if (resp == '2') {
            System.out.println("Digite seu email:");
            String email= sc.nextLine();
            System.out.println("Digite sua senha:");
            String senha= sc.nextLine();
            Cliente user = new Cliente(email, senha);

            if (!user.verificarEmail()) {
                if (user.cadastrarUsuario()) {
                    System.out.println(Cadastro.REALIZADO);
                } else {
                    System.out.println(Cadastro.NAO_REALIZADO);
                }
            }
            else
                System.out.println(Cadastro.EXISTENTE);
        }
    }

    // Menu que mostra as opções cardapio, carrinho e sair
    public void menuOpcoes() throws SQLException {
        char resp;

        do {
            System.out.println(
                    "=================================\n"+
                            "Selecione o que gostaria de fazer\n"+
                            "1- Ver cardápio\n"+
                            "2- Ver carrinho\n"+
                            "3- Sair\n" +
                            "================================="
            );
            resp= sc.next().charAt(0);

            if (resp=='1') {
                System.out.println(RespostasMenu.ABRINDO_CARDAPIO);
                menuCardapio();
            }
            else if (resp=='2') {
                System.out.println(RespostasMenu.ABRINDO_CARRINHO);
                menuCarrinho();
            }
            else if (resp=='3') {
                System.out.println(RespostasMenu.SAINDO);
            }
            else
                System.out.println(RespostasMenu.RESPOSTA_INVALIDA);

        } while (resp!= '3');

        sc.close();
    }

    // Menu de exibição de cardapio
    public void menuCardapio() throws SQLException {
        System.out.println("Selecione o número do item que gostaria de adicionar ao carrinho");
        System.out.println(cardapio.exibirCardapio());
        carrinho.setCardapio(cardapio);

        boolean validacao= false; // Valida o try como condição no do while
        int prod;
        do {
            try {
                prod = sc.nextInt();
                carrinho.setIndiceAtual(prod);

                if (carrinho.adicionarProduto()) {
                    System.out.println(AdicionarCarrinho.PRODUTO_ADICIONADO);
                } else
                    System.out.println(AdicionarCarrinho.PRODUTO_INVALIDO);

                validacao= true;
            } catch (InputMismatchException e) {
                System.out.println(RespostasMenu.RESPOSTA_INVALIDA);
                sc.nextLine(); // Limpa o buffer do scanner
            }
        } while (!validacao);
    }

    // Menu de exibição de carrinho e confirmação de compra
    public void menuCarrinho() throws SQLException {
        System.out.println(
                "=============================\n"+
                        carrinho.exibirCarrinho()+
                        String.format("Preço total: R$%.2f%n", carrinho.calcularPreco())+
                        "\n============================="+
                        "\n1- Ir para o pagamento"+
                        "\n2- Voltar às compras"
        );
        char resp;

        do {
            resp = sc.next().charAt(0);

            if (resp == '1') {
                pagamento();
            }
            else if (resp=='2') {
                System.out.println(RespostasMenu.SAINDO);
            }
            else
                System.out.println(RespostasMenu.RESPOSTA_INVALIDA);
        } while (resp!= '2');
    }

    // Menu de pagamento
    public void pagamento() {
        System.out.println(
                "=============================\n"+
                        "Selecione o método de pagamento:\n"+
                        "1- PIX\n"+
                        "2- Cartão\n"+
                        "3- Dinheiro\n"+
                        "============================="
        );
        char pay;

        do {
            pay= sc.next().charAt(0);

            if (pay!= '1' && pay!='2' && pay!='3') {
                System.out.println(RespostasMenu.RESPOSTA_INVALIDA);
            }

        } while (pay!= '1' && pay!='2' && pay!='3');

        Pedido pedido= new Pedido(sc.nextLine());

        if (pay== '1') {
            System.out.println(
                    "Chave de formaPagamento via PIX:" +
                            "\ne8b2a1c4-5d9f-4b7e-a123-bc90d1f56789" +
                            "\nAperte ENTER para confirmar o formaPagamento!"
            );
            sc.nextLine(); // Espera pressionar ENTER
            System.out.println(Pagamento.PAGAMENTO_AUTORIZADO);
            System.out.println(Pagamento.PEDIDO_REALIZADO);
            System.out.println("Número do pedido: " + pedido.gerarNumeroPedido());
        }
        else if (pay== '2') {
            System.out.println("Digite o número do cartão: ");

            if (pedido.verificarCartao()) {
                System.out.println(Pagamento.PAGAMENTO_AUTORIZADO);
                System.out.println("Número do pedido: " + pedido.gerarNumeroPedido());
            }
            else
                System.out.println(Pagamento.PAGAMENTO_NAO_AUTORIZADO);
        }
        else {
            System.out.println(Pagamento.PAGAMENTO_AUTORIZADO);
            System.out.println("O dinheiro será recebido pelo entregador.");
            System.out.println(Pagamento.PEDIDO_REALIZADO);
            System.out.println("Número do pedido: " + pedido.gerarNumeroPedido());
        }
    }
}
