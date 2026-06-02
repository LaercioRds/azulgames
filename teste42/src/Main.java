import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String usuario = "Mendes";
        double saldo = 0;
        int opcaoPrincipal = 0;
        int opcaoSaldo = 0;
        int opcaoJogos = 0;
        int opcaoConfirmacao = 0;
        double valorAdicionado = 0;
        String meusJogos = "";

        String menuInicial = """
                ****************************************
                
                BEM VINDO A AZUL GAMES
                
                1 - SALDO
                
                2 - LISTA DE JOGOS
                
                3 - MEUS JOGOS
                
                4 - SAIR
                
                ****************************************
                """;

        String menuDeSaldo = """
                ****************************************
                
                INFORMAÇÕES DE SALDO
                
                1 - CONSULTAR SALDO
                
                2 - ADCIONAR VALOR
                
                3 - VOLTAR PARA O MENU INICIAL
                
                ****************************************
                """;

        String adicionarSaldo = """
                ****************************************
                
                QUAL FORMA DE PAGAMENTO?
                
                1 - PIX
                
                2 - CARTÃO DE CRÉDITO/DÉBIDO
                
                3 - BOLETO
                
                4 - VOLTAR AO MENU INICIAL
                
                ****************************************
                """;

        String menuDeJogos = """
                ****************************************
                
                LISTA DE JOGOS DISPONÍVEIS PARA COMPRAR
                
                1 - ASSASSINS CREED SHADOWS : R$299,00
                
                2 - BATTLEFIELD 4 : R$34,00
                
                3 - BLACK MYTH: WUKONG : R$249,00
                
                4 - DARK SOULS II : R$19,00
                
                5 - ELDEN RING : R$199,00
                
                6 - GENSHIN IMPACT : GRÁTIS
                
                7 - MORTAL KOMBAT : R$109,00
                
                8 - NIER: AUTOMATA : R$49,00
                
                9 - PUYO PUYO TETRIS : R$2,49
                
                10 - STUMBLE GUYS : GRÁTIS
                
                11 - VOLTAR AO MENU INICIAL
                
                ****************************************
                """;

        String menuDeConfirmacao = """
                ****************************************
                
                DESEJA CONTINUAR?
                
                1 - SIM
                
                2 - NÃO
                
                3 - VOLTAR AO MENU INICIAL
                
                ****************************************
                """;

        Scanner input = new Scanner(System.in);

        while (opcaoPrincipal != 4) {
            System.out.println(menuInicial);
            opcaoPrincipal = input.nextInt();
            if (opcaoPrincipal == 1) {
                System.out.println(menuDeSaldo);
                opcaoSaldo = input.nextInt();
                if (opcaoSaldo == 1) {
                    System.out.println("Seu saldo é: " + saldo);
                } else if (opcaoSaldo == 2) {
                    System.out.println("Qual valor você deseja adicionar?");
                    valorAdicionado = input.nextDouble();
                    System.out.println("Valor adicionado com sucesso!");
                    saldo += valorAdicionado;
                    System.out.println("Saldo atual: " + saldo);
                } else if (opcaoSaldo == 3) {
                    System.out.println("Voltando para o menú principal");
                } else {
                    System.out.println("Opção inválida!");
                }
            } else if (opcaoPrincipal == 2) {
                System.out.println(menuDeJogos);
                opcaoJogos = input.nextInt();
                if (opcaoJogos == 1) {
                    System.out.println("""
                            ****************************************
                            Assassins Creed Shadows
                            
                            Valor da Compra: R$299,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 299) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 299;
                            meusJogos += "Assassins Creed Shadows\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 2) {
                    System.out.println("""
                            ****************************************
                            Battlefield 4
                            
                            Valor da Compra: R$34,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 34) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 34;
                            meusJogos += "Battlefield 4\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 3) {
                    System.out.println("""
                            ****************************************
                            Black Myth: Wukong
                            
                            Valor da Compra: R$249,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 249) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 249;
                            meusJogos += "Black Myth: Wukong\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 4) {
                    System.out.println("""
                            ****************************************
                            Dark Souls II
                            
                            Valor da Compra: R$19,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 19) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 19;
                            meusJogos += "Dark Souls II\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 5) {
                    System.out.println("""
                            ****************************************
                            Elden Ring
                            
                            Valor da Compra: R$199,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 199) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 199;
                            meusJogos += "Elden Ring\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 6) {
                    System.out.println("""
                            ****************************************
                            Genshin Impact
                            
                            Gratuito para jogar
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 0) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 0;
                            meusJogos += "Genshin Impact\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 7) {
                    System.out.println("""
                            ****************************************
                            Mortal Kombat
                            
                            Valor da Compra: R$109,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 109) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 109;
                            meusJogos += "Mortal Kombat\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 8) {
                    System.out.println("""
                            ****************************************
                            Nier: Automata
                            
                            Valor da Compra: R$49,00
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 49) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 49;
                            meusJogos += "Nier: Automata\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 9) {
                    System.out.println("""
                            ****************************************
                            Puyo Puyo Tetris
                            
                            Valor da Compra: R$2,49
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 2.49) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 2.49;
                            meusJogos += "Puyo Puyo Tetris\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 10) {
                    System.out.println("""
                            ****************************************
                            Stumble Guys
                            
                            Gratuito para jogar
                            
                            Deseja continuar?
                            
                            1 - Sim
                            
                            2 - Não
                            ****************************************
                            """);
                    opcaoConfirmacao = input.nextInt();
                    if (opcaoConfirmacao == 1) {
                        if (saldo < 0) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo -= 0;
                            meusJogos += "Stumble Guys\n";
                            System.out.println("Compra feita com sucesso, aproveite o game!");
                            System.out.println("Saldo atual: " + saldo);
                        }
                    } else if (opcaoConfirmacao == 2) {
                        System.out.println("Compra cancelada!");
                    } else {
                        System.out.println("Opção inválida!");
                    }
                } else if (opcaoJogos == 11) {
                    System.out.println("Voltando ao menu principal");
                } else {
                    System.out.println("Opção inválida!");
                }
            } else if (opcaoPrincipal == 3) {
                if (meusJogos.isEmpty()) {
                    System.out.println("Você ainda não possui nenhum jogo");
                } else {
                    System.out.println(meusJogos);
                }
            } else if (opcaoPrincipal == 4) {
                System.out.println("Até a próxima");
            } else {
                System.out.println("Opção inválida!");
            }


        }

    }

}
