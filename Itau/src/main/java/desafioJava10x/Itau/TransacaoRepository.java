package desafioJava10x.Itau;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TransacaoRepository {

    List<TransacaoRequest> transacoes = new ArrayList<>();

    public void salvaTransacao(TransacaoRequest transacaoRequest){
        transacoes.add(transacaoRequest);
    }
    public List<TransacaoRequest> listar(){
        return transacoes;
    }
    public void deletar(){
        transacoes.clear();
    }
}
