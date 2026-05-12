package br.com.fiap.hackgov.view;

import br.com.fiap.hackgov.model.Anexo;
import br.com.fiap.hackgov.model.Cidadao;
import br.com.fiap.hackgov.model.Gestor;
import br.com.fiap.hackgov.model.Solicitacao;

import java.util.Scanner;

public class Menu {
    private static void exibirMenu(){
        System.out.println("Você deve escolher uma opção:");
        System.out.println("1-Cadastrar");
        System.out.println("2-Fazer solicitação");
        System.out.println("3-Acompanhar histórico da solicitação");
        System.out.println("4-Ver status da minha solicitação");
        System.out.println("5-Sair");
    }

    private static Cidadao cadastrarCidadao(){
        Cidadao cidadao = new Cidadao();
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o id do cidadão: ");
        cidadao.setId(Integer.parseInt(sc.nextLine()));
        System.out.println("Nome: ");
        cidadao.setNome(sc.nextLine());
        System.out.println("Cpf: ");
        cidadao.setCpf(sc.nextLine());
        System.out.println("Email:");
        cidadao.setEmail(sc.nextLine());
        System.out.println("Senha: ");
        cidadao.setSenha(sc.nextLine());
        System.out.println("Telefone: ");
        cidadao.setTelefone(sc.nextLine());

        return cidadao;
    }

    private static Gestor cadastrarGestor(){
        Gestor gestor = new Gestor();
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o id do gestor: ");
        gestor.setId(Integer.parseInt(sc.nextLine()));
        System.out.println("Nome: ");
        gestor.setNome(sc.nextLine());
        System.out.println("Email: ");
        gestor.setEmail(sc.nextLine());
        System.out.println("Senha: ");
        gestor.setSenha(sc.nextLine());
        System.out.println("Setor: ");
        gestor.setSetor(sc.nextLine());
        System.out.println("Perfil de acesso: ");
        gestor.setPerfilAcesso(sc.nextLine());

        return gestor;
    }

    private static Solicitacao cadastrarSolicitacao(){
        Solicitacao solicitacao = new Solicitacao();
        Scanner sc = new Scanner(System.in);
        System.out.println("Id: ");
        solicitacao.setId(Integer.parseInt(sc.nextLine()));
        System.out.println("Protocolo: ");
        solicitacao.setProtocolo(sc.nextLine());
        System.out.println("Categoria: ");
        solicitacao.setCategoria(sc.nextLine());
        System.out.println("Descrição: ");
        solicitacao.setDescricao(sc.nextLine());
        System.out.println("Localização: ");
        solicitacao.setLocalizacao(sc.nextLine());
        System.out.println("Status: ");
        solicitacao.setStatus(sc.nextLine());
        solicitacao.setHistorico("Solicitação criada com status: " + solicitacao.getStatus());

        return solicitacao;
    }

    private static Anexo cadastrarAnexo(){
        Anexo anexo = new Anexo();
        Scanner sc = new Scanner(System.in);
        System.out.println("Id: ");
        anexo.setId(Integer.parseInt(sc.nextLine()));
        System.out.println("Nome do Arquivo: ");
        anexo.setNomeArquivo(sc.nextLine());
        System.out.println("Tipo do Arquivo: ");
        anexo.setTipoArquivo(sc.nextLine());
        System.out.println("Caminho do Arquivo: ");
        anexo.setCaminhoArquivo(sc.nextLine());

        return anexo;
    }

    private static void acompanharHistorico(Solicitacao solicitacao){
        if (solicitacao == null){
            System.out.println("Nenhuma solicitação cadastrada.");
        } else {
            System.out.println("Histórico da solicitação:");
            System.out.println("Protocolo: " + solicitacao.getProtocolo());
            System.out.println(solicitacao.getHistorico());
        }
    }

    private static void verStatus(Solicitacao solicitacao){
        if (solicitacao == null){
            System.out.println("Nenhuma solicitação cadastrada.");
        } else {
            System.out.println("Status da solicitação:");
            System.out.println("Protocolo: " + solicitacao.getProtocolo());
            System.out.println("Status atual: " + solicitacao.getStatus());
        }
    }




    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        Cidadao cidadao = null;
        Gestor gestor = null;
        Solicitacao solicitacao = null;
        Anexo anexo = null;
        int op;
        int op2;
        do{
            exibirMenu();
            op = Integer.parseInt(sc.nextLine());
            switch(op){
                case 1:
                    System.out.println("Você é cidadão ou gestor público?");
                    System.out.println("1-Cidadão");
                    System.out.println("2-Gestor");
                    op2 = Integer.parseInt(sc.nextLine());
                    switch (op2){
                        case 1:
                            cidadao = cadastrarCidadao();
                            break;
                        case 2:
                            gestor = cadastrarGestor();
                            break;
                        default:
                            System.out.println("Opção Inválida!");
                    }
                    break;

                case 2:
                    System.out.println("Vamos realizar uma solicitação!");
                    solicitacao = cadastrarSolicitacao();
                    System.out.println("Você deseja anexar algo? \n1-Sim\n2-Não");
                    op2 = Integer.parseInt(sc.nextLine());
                    if (op2 == 1)
                        anexo = cadastrarAnexo();
                    else
                        System.out.println("Nenhum anexo feito");
                    break;

                case 3:
                    acompanharHistorico(solicitacao);
                    break;

                case 4:
                    verStatus(solicitacao);
                    break;

                case 5:
                    System.out.println("Finalizando o siustema! Obrigado :)");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        }while(op!=5);

    }

}
