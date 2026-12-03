package edu.ifsp.infraasset.report;

import edu.ifsp.infraasset.model.Equipamento;
import java.util.List;

public interface FormatadorRelatorio {
    // Contrato comum: recebe equipamentos e devolve o relatório como texto.
    String formatar(List<Equipamento> equipamentos);
}
