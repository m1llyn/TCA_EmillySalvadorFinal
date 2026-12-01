
public class EmillySalvador_TCA{


    public static int[] randomFrutaEPosicao(char[][] tabuleiro, int [] chances){

        int linhaFruta = 0, colunaFruta = 0;
        int numRandom = BibliotecaTCA.sortearComProbabilidades(chances);//sorteia o lugar(0,1,2,3) não a % !!;
        char frutaSorteada = ' ';
        int pontosAdicionar = 0;
        int cor;

        
        if(numRandom == 0){
            frutaSorteada = 'A';//Açaí
            pontosAdicionar = 1;
 //           cor = 135;

        } else if (numRandom == 1){
            frutaSorteada = 'M';//melancia
            pontosAdicionar = 2;
//            cor = 196;

        } else if (numRandom == 2){
            frutaSorteada = 'K';//kiwi
            pontosAdicionar = +3;
//            cor = 22;

        } else {
            frutaSorteada = 'L';//laranja
            pontosAdicionar = +6;
//
        }
        

        do {
            linhaFruta = (int) (Math.random() * 18) + 1;
            colunaFruta = (int) (Math.random() * 36) + 1;
        } while (tabuleiro[linhaFruta][colunaFruta] != ' ');

        // Coloca a fruta direto na matriz
        tabuleiro[linhaFruta][colunaFruta] = mudarCor(cor);
        tabuleiro[linhaFruta][colunaFruta] = frutaSorteada;

        return new int[]{linhaFruta, colunaFruta, pontosAdicionar};

    }

    public static void main(String[] args) {

    // limao = "L";-3corpo;
    // melancia = "M";+2 corpo;
    // kiwi = "K"; +3;
    // Açaí = "A";+1 corpo;

    int [] posFruta = {0,0,0};// o ultimo zero é o valor da fruta/ pontos adicionar no metodo randomFruta...
    int tamanhoCobra = 3;
    int pontuacao = 0;
    int velocidade = 150; 
    int []snakeLinha = new int [648];
    int []snakeColuna = new int [648];
    int linhaFruta = 0;
    int colunaFruta = 0;
    char direcao = 'd';
    final int LINHA_INICIAL = 10;
    final int COLUNA_INICIAL = 10;
    final char COBRA = 'O';
    final char PAREDE = '#';
    int[] chances  = {35,35,20,10};
    int linhaCauda;
    int colunaCauda;
    char teclaAnterior = ' ';
    
    boolean frutaNoTabuleiro = false;

    char [][] tabuleiro={ //20 linhas 2 paredes; 38 colunas 2 paredes
                            {'#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', '#', '\n'},
                            {'#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '#', '\n'},
                        };


    //cria a primeira fruta
    if (frutaNoTabuleiro == false) {
        posFruta = randomFrutaEPosicao(tabuleiro,chances);
        linhaFruta = posFruta[0];
        colunaFruta = posFruta[1];
        frutaNoTabuleiro = true;
    }

    //dita a posição da primeira cobra de 3 pedaços 
    for(int i=0; i<tamanhoCobra; i++){
        snakeLinha[i] = LINHA_INICIAL;
        if(i==0){
            snakeColuna[i] = COLUNA_INICIAL;

        } else {
        snakeColuna [i] = COLUNA_INICIAL - i;

        }
    }

    //printa primeira cobra
    for(int i = 0; i < tamanhoCobra; i++){
        tabuleiro[snakeLinha[i]][snakeColuna[i]] = 'O';
    }


    WOW.mudarCor(119);
    System.out.println("\n\n\n");
    System.out.println("                                           /\\ \\                                  ");
    System.out.println("                      ____    ___      __  \\ \\ \\/'\\      __                      ");
    System.out.println("                     /',__\\ /' _ `\\  /'__`\\ \\ \\ , <    /'__`\\                    ");
    System.out.println("                    /\\__, `\\/\\ \\/\\ \\/\\ \\L\\.\\_\\ \\ \\\\`\\ /\\  __/                    ");
    System.out.println("                    \\/\\____/\\ \\_\\ \\_\\ \\__/.\\_\\\\ \\_\\ \\_\\ \\____\\                   ");
    System.out.println("                     \\/___/  \\/_/\\/_/\\/__/\\/_/ \\/_/\\/_/\\/____/  ");
    System.out.println("\n\n");

    System.out.println("Informações:\nUse W,A,S,D para direcionar o movimento.\nLaranja(L)= diminui o tamanho da cobra por -3 e adiciona 6 pontos!!\nMelancia(M)= +2 corpo e pontos;\n Kiwi(K)= +3 corpo e pontos;\n Açaí(A)= +1 corpo e pontos.\n");
    System.out.println("Aperte C para começar!! :D");

    int tecla = BibliotecaTCA.obtemTeclaPressionada();


    if (tecla == 'c'){

        BibliotecaTCA.tocarSom("/media/aluno/DF71-085B/TCA_EmillySalvador/som/bensound-funnysong (1).wav", false);

        while (true) {
        
            BibliotecaTCA.esconderCursor();
            BibliotecaTCA.limparTela();

            System.out.println("\n\n");
            System.out.println("Use W,A,S,D para direcionar o movimento. ESC para sair.");

            //printa o tabuleiro
            for (int i = 0; i < tabuleiro.length; i++) {
                System.out.print(tabuleiro[i]);
            }


            BibliotecaTCA.escreverEm(24, 1, "\nPontuação: " + pontuacao + "\n\n");


            //obtem tecla
            if (BibliotecaTCA.pressionouTecla()) {
            tecla = BibliotecaTCA.obtemTeclaPressionada();
            if (tecla == 'w') direcao = 'w';
            if (tecla == 's') direcao = 's';
            if (tecla == 'a') direcao = 'a';
            if (tecla == 'd') direcao = 'd';
            if (tecla == 27) break; // ESC sai do jogo
            teclaAnterior = direcao;
            if (tecla!='w'||tecla!='s'||tecla!='a'||tecla!='d'||tecla!=27) {
                direcao = teclaAnterior;
            }

            }

            //salva cauda
            linhaCauda=snakeLinha[tamanhoCobra-1];
            colunaCauda=snakeColuna[tamanhoCobra-1];

            //move as casas cobrinha
            for(int i= tamanhoCobra-1; i>0; i--){
                snakeLinha[i] = snakeLinha[i-1];
                snakeColuna[i]= snakeColuna[i-1];
            }

            //Anda um passo na direção atual (mesmo sem apertar nada)
            if (direcao == 'w') snakeLinha[0]--;
            if (direcao == 's') snakeLinha[0]++;
            if (direcao == 'a') snakeColuna[0]--;
            if (direcao == 'd') snakeColuna[0]++;

            //Verifica colisão com a parede ou com o próprio corpo
            if (tabuleiro[snakeLinha[0]][snakeColuna[0]] == PAREDE || tabuleiro[snakeLinha[0]][snakeColuna[0]] == COBRA) {
                BibliotecaTCA.tocarSom("/media/aluno/DF71-085B/TCA_EmillySalvador/som/game-over-pou-adjusted-louder.wav", false);
                BibliotecaTCA.escreverEm(25, 1, "\nGAME OVER!\n\n");
                BibliotecaTCA.esperar(1000);
                break;
            }
        
            //adiciona pontuação e corpo
            if (snakeLinha[0]==linhaFruta&&snakeColuna[0]==colunaFruta){
                BibliotecaTCA.tocarSom("/media/aluno/DF71-085B/TCA_EmillySalvador/som/pou-comendo-adjusted.wav", false);
                frutaNoTabuleiro = false;

            if (velocidade > 50) {
                velocidade -= 5; // Diminui 5ms a cada fruta (fica gradual e não injogável)
            }
                    
                if (posFruta[2] == 6) {
                    if(tamanhoCobra-3<1){
                        tamanhoCobra += 3;
                        pontuacao += 6;
                        
                    } else{
                        tamanhoCobra -=3;
                        pontuacao += 6; 

                        //exclui as 3 ultimas posições da cobra apos comer o limão
                        for (int i = tamanhoCobra; i < tamanhoCobra + 3; i++) {
                            tabuleiro[snakeLinha[i]][snakeColuna[i]] = ' ';
                        }
                    }

                } else {
                    tamanhoCobra += posFruta[2];
                    pontuacao += posFruta[2];

                }

                if(pontuacao>=67){
                    BibliotecaTCA.mudarCor(BibliotecaTCA.AZUL);
                    BibliotecaTCA.escreverEm(26, 1, "\nVocê ultrapassou 67 pontos!!!+10000 Aura!!!\n\n");
                    BibliotecaTCA.mudarCor(BibliotecaTCA.COR_PADRAO);

                }


            }


            //cria nova fruta
            if (frutaNoTabuleiro == false) {
                    posFruta = randomFrutaEPosicao(tabuleiro,chances);
                    linhaFruta = posFruta[0];
                    colunaFruta = posFruta[1];
                    frutaNoTabuleiro = true;
                }

            // Desenha a cobra a cada volta do loop 
            for (int i = 0; i < tamanhoCobra; i++) {
                tabuleiro[snakeLinha[i]][snakeColuna[i]] = COBRA;
                
            }

            tabuleiro[linhaCauda][colunaCauda]=' ';

            BibliotecaTCA.esperar(velocidade);

            }

        }

        WOW.mudarCor(WOW.COR_PADRAO);
    }   
} 

// Musica de fundo---> Royalty Free Music: Bensound.com/royalty-free-music
//License code: AWLWUIOH3K6USMSM
//Artist: : Benjamin Tissot
