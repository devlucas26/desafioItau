package desafioJava10x.Itau;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Service
public class TransacaoService {

    public void validadarTransacoes(TransacaoRequest transacaoRequest){

        if(transacaoRequest == null){
            throw new IllegalArgumentException("Erro: corpo da requisição não foi preenchido e está vazio");
        }
        if (transacaoRequest.getValor() == null){
            throw new IllegalArgumentException("Erro: valor da transacao não preenchido");
        }
        if (transacaoRequest.getDataHora() == null){
            throw new IllegalArgumentException("Erro: valor da data não pode ser nulo");
        }
        if (transacaoRequest.getValor().compareTo(BigDecimal.ONE) < 0){
            throw new IllegalArgumentException("Erro: valor da transacao é menor que zero");
        }
        if (transacaoRequest.getDataHora().isAfter(OffsetDateTime.now())){
            throw new IllegalArgumentException("Erro: data da transacao não pode ser maior que a data atual");
        }
    }
}
