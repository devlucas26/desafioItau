package desafioJava10x.Itau;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    private TransacaoService service;
    private List<TransacaoRequest> listaTransacoes = new ArrayList<>();

    public TransacaoController(TransacaoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<TransacaoRequest> transacao(@RequestBody TransacaoRequest transacaoRequest){
        try{
            service.validadarTransacoes(transacaoRequest);
            listaTransacoes.add(transacaoRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .build();
        } catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        }
    }
    @GetMapping
    public List<TransacaoRequest> listar(){
        return listaTransacoes;
    }
}
