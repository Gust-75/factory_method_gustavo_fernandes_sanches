package app;

import notificacoes.ServicoNotificacao;
import notificacoes.email.FabricaEmail;
import notificacoes.sms.FabricaSms;
import ui.android.AppAndroid;
import ui.ios.AppIos;

import java.util.Scanner;

public class Main {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean rodando = true;

        while (rodando) {
            System.out.println("\nOlá, bem-vindo ao app");
            System.out.println("O que deseja fazer?");
            System.out.println("1: renderizar app Android");
            System.out.println("2: renderizar app iOS");
            System.out.println("3: notificar por e-mail");
            System.out.println("4: notificar por SMS");
            System.out.println("Para sair, digite qualquer outra coisa.");

            String opcao = sc.nextLine();

            switch (opcao) {
                case "1":
                    new AppAndroid().renderizar();
                    break;
                case "2":
                    new AppIos().renderizar();
                    break;
                case "3":
                    System.out.println("Para qual e-mail?");
                    String email = sc.nextLine();
                    System.out.println("Qual a mensagem?");
                    String msgEmail = sc.nextLine();
                    new ServicoNotificacao(new FabricaEmail()).notificar(email, msgEmail);
                    break;
                case "4":
                    System.out.println("Para qual telefone? (somente números)");
                    String telefone = sc.nextLine();
                    System.out.println("Qual a mensagem?");
                    String msgSms = sc.nextLine();
                    new ServicoNotificacao(new FabricaSms()).notificar(telefone, msgSms);
                    break;
                default:
                    rodando = false;
            }
        }

        sc.close();
    }
}