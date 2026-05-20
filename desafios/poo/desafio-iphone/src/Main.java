import modelo.Iphone;
public class Main {
    public static void main(String[] args) throws Exception {
        Iphone iphone = new Iphone();

        iphone.tocar();
        iphone.selecionarMusica("In Da Club - 50 Cent");
        iphone.pausar();

        iphone.ligar("40028922");
        iphone.atender();
        iphone.iniciarCorreioVoz();

        iphone.exibirPagina("https://www.google.com");
        iphone.adicionarNavaAba();
        iphone.atualizarPagina();
    }
}
