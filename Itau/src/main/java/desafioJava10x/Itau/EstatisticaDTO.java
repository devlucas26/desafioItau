package desafioJava10x.Itau;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class EstatisticaDTO {

    private Long count;
    private Double sum;
    private Double avg;
    private Double min;
    private Double max;
}
