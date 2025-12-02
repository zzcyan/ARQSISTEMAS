package br.com.deposito.pagamento;

import br.com.deposito.dominio.TipoPagamento;

// Factory para criacao de objetos de pagamento
public class PagamentoFactory {

    public static Pagamento criarPagamento(TipoPagamento tipo) {
        return switch (tipo) {
            case PIX -> new PagamentoPix();
            case CARTAO -> new PagamentoCartao();
        };
    }
}
