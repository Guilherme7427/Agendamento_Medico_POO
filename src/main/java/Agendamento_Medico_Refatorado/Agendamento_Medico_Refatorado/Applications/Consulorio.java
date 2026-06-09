package Agendamento_Medico_Refatorado.Applications;

import Agendamento_Medico_Refatorado.Agendamento_Medico_Refatorado.Applications.Menu_Consultorio;

public class Consulorio {
    static void main(String[] args) {
        System.out.println("===== BEM VINDO AO AGENDAMENTO MEDICO! =====");

        Menu_Consultorio menu = new Menu_Consultorio();
        menu.menuPrincipal();
    }
}
