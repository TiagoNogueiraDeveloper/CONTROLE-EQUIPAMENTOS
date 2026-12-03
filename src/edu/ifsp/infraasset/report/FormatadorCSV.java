package edu.ifsp.infraasset.report;

import edu.ifsp.infraasset.model.Equipamento;
import java.util.List;
import java.util.Locale;

// Implementa o contrato do relatório usando linhas e colunas separadas por ponto e vírgula.
public class FormatadorCSV implements FormatadorRelatorio {
    @Override
    public String formatar(List<Equipamento> equipamentos) {
        StringBuilder texto = new StringBuilder();
        texto.append("categoria;codigo;descricao;valor;status;depreciacao_anual\n");
        // Cada equipamento gera uma linha. Locale.US fixa o ponto decimal.
        for (Equipamento e : equipamentos) {
            texto.append(String.format(Locale.US, "%s;%s;%s;%.2f;%s;%.2f\n",
                    e.getCategoria(), e.getCodigoPatrimonio(), e.getDescricao(),
                    e.getValor(), e.getStatusManutencao(), e.calcularDepreciacaoAnual()));
        }
        return texto.toString();
    }
}
