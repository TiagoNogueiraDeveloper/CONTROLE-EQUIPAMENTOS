package edu.ifsp.infraasset.report;

import edu.ifsp.infraasset.model.Equipamento;
import java.util.List;
import java.util.Locale;

public class FormatadorHTML implements FormatadorRelatorio {
    @Override
    public String formatar(List<Equipamento> equipamentos) {
        StringBuilder texto = new StringBuilder();
        texto.append("<!DOCTYPE html>\n<html>\n<head>\n<meta charset=\"UTF-8\">\n");
        texto.append("<title>InfraAsset - Relatório</title>\n</head>\n<body>\n");
        texto.append("<h1>Relatório de equipamentos</h1>\n<table border=\"1\">\n<thead>\n");
        texto.append("<tr><th>Categoria</th><th>Código</th><th>Descrição</th>");
        texto.append("<th>Valor</th><th>Status</th><th>Depreciação anual</th></tr>\n");
        texto.append("</thead>\n<tbody>\n");
        // Cada equipamento gera uma linha da tabela HTML.
        for (Equipamento e : equipamentos) {
            texto.append(String.format(Locale.US,
                    "<tr><td>%s</td><td>%s</td><td>%s</td><td>%.2f</td><td>%s</td><td>%.2f</td></tr>\n",
                    e.getCategoria(), e.getCodigoPatrimonio(), e.getDescricao(),
                    e.getValor(), e.getStatusManutencao(), e.calcularDepreciacaoAnual()));
        }
        texto.append("</tbody>\n</table>\n</body>\n</html>\n");
        return texto.toString();
    }
}
