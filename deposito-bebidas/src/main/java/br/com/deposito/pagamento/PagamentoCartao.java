package br.com.deposito.pagamento;

import br.com.deposito.dominio.TipoPagamento;
import br.com.deposito.util.Logger;

// Implementacao Strategy para pagamento via Cartao
public class PagamentoCartao implements Pagamento {

    private double valor;
    private final Logger logger = Logger.getInstancia();

    @Override
    public void processar(double valor) {
        logger.info("Processando pagamento via CARTAO...");
        logger.info("Aguardando aprovacao da operadora...");
        this.valor = valor;
        logger.sucesso(String.format("Pagamento CARTAO de R$ %.2f aprovado!", valor));
    }

    @Override
    public double getValor() {
        return valor;
    }

    @Override
    public TipoPagamento getTipo() {
        return TipoPagamento.CARTAO;
    }
}
