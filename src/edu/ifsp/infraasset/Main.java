package edu.ifsp.infraasset;

import edu.ifsp.infraasset.service.Inventario;
import edu.ifsp.infraasset.ui.MenuTerminal;

public class Main {
    public static void main(String[] args) {
        // Compartilha o mesmo inventário com o menu durante toda a execução.
        Inventario inventario = new Inventario();
        MenuTerminal menu = new MenuTerminal(inventario);
        menu.iniciar();
    }
}
