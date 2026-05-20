package modelo;

import interfaces.AparelhoTelefonico;
import interfaces.NavegadorInternet;
import interfaces.ReprodutorMusical;

public class Iphone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {
    // Reprodutor Musical
    @Override
    public void tocar(){
        System.out.println("Tocando música...");
    }
    @Override
    public void pausar(){
        System.out.println("Música pausada.");
    }
    @Override
    public void selecionarMusica(String musica){
        System.out.println("Selecionando música: " + musica);
    }

    // Aparelho Telefonico
    @Override
    public void ligar(String numero){
        System.out.println("Ligar para " + numero + "...");
    }

    public void atender(){
        System.out.println("Atendendo chamada...");
    }
    @Override
    public void iniciarCorreioVoz(){
        System.out.println("Iniciando correio de voz...");
    }

    // Navegador Internet
    @Override
    public void exibirPagina(String url){
        System.out.println("Exibindo página: " + url);
    }
    @Override
    public void adicionarNavaAba(){
        System.out.println("Adicionando nova aba...");
    }
    @Override
    public void atualizarPagina(){
        System.out.println("Atualizando página...");
    }
    
}
