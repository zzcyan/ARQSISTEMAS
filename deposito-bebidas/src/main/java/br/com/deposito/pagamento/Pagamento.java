package br.com.deposito.pagamento;

import br.com.deposito.dominio.TipoPagamento;

// Interface Strategy para processamento de pagamentos
public interface Pagamento {

    void processar(double valor);

    double getValor();

    TipoPagamento getTipo();
}
