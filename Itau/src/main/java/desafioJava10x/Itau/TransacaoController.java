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
    private TransacaoRepository transacaoRepository;

    public TransacaoController(TransacaoService service, TransacaoRepository transacaoRepository) {
        this.service = service;
        this.transacaoRepository = transacaoRepository;
    }

    @PostMapping
    public ResponseEntity<TransacaoRequest> transacao(@RequestBody TransacaoRequest transacaoRequest){
        try{
            service.validadarTransacoes(transacaoRequest);
            transacaoRepository.salvaTransacao(transacaoRequest);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .build();
        } catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).build();
        } catch (Exception badresquest){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    @GetMapping
    public List<TransacaoRequest> transacoes(){
        return transacaoRepository.listar();
    }
    @DeleteMapping
    public ResponseEntity<String> deletar(){
        transacaoRepository.deletar();
        return ResponseEntity.ok().build();
    }
}
