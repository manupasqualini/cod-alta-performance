package exercicio4Processador;

import filas.FilaInt;

import java.util.Scanner;

public class Processador {
    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
        FilaInt fila = new FilaInt();
        fila.init();
        int opcao;
        do{
            System.out.println("1- Insere processo na fila");
            System.out.println("2- Executa processo ");
            System.out.println("3- Shutdown");
            opcao = le.nextInt();
            switch (opcao){
                case 1:
                    System.out.print("Informe pid do processo: ");
                    int pid = le.nextInt();
                    fila.enqueue(pid);
                    break;
                case 2:
                    if (fila.isEmpty()){
                        System.out.println("Não há processos aguardando na fila");
                    }
                    else{
                        pid = fila.dequeue();
                        System.out.println("Processo: "+ pid +" será executado agora");
                        System.out.println("... Execução do processo...");
                        System.out.print("Processo concluiu? (1- sim): ");
                        int resp = le.nextInt();
                        if (resp == 1){
                            System.out.println("Processo"+pid+" foi concluído com sucesso");
                        }
                        else{
                            fila.enqueue(pid);
                        }
                    }
                    break;
                case 3:
                    /*
                    Falta alterar conforme enunciado
                     */
                    if (!fila.isEmpty()){
                        System.out.println("Ainda há processos na fila");
                        opcao = 0;
                    }
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (opcao!=3);
    }
}
