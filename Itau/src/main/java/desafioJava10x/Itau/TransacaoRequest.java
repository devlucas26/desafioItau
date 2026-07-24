package desafioJava10x.Itau;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class TransacaoRequest {

    private BigDecimal valor;
    private OffsetDateTime dataHora;
}
