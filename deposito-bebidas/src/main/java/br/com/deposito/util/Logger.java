package br.com.deposito.util;

// Logger Singleton para registro de mensagens no console
public class Logger {

    private static Logger instancia;

    private Logger() {
    }

    public static Logger getInstancia() {
        if (instancia == null) {
            instancia = new Logger();
        }
        return instancia;
    }

    public void info(String mensagem) {
        System.out.println("[INFO] " + mensagem);
    }

    public void erro(String mensagem) {
        System.out.println("[ERRO] " + mensagem);
    }

    public void sucesso(String mensagem) {
        System.out.println("[SUCESSO] " + mensagem);
    }
}
