package Agendamento_Medico_Refatorado.Agendamento_Medico_Refatorado.Applications;

import Agendamento_Medico_Refatorado.Agendamento_Medico_Refatorado.Entities.Especialista;
import Agendamento_Medico_Refatorado.Entities.Paciente;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Menu_Consultorio {
    Scanner sc = new Scanner(System.in);

    Paciente paciente = new Paciente();

    public void menuPrincipal() {

        /*
        CPFS PARA SEREM USADOS
        473.928.150-41
        829.104.730-52
        105.837.420-98
         */
        //Encontrar o paciente para consulta
        try {
            System.out.println("Digite seu CPF");
            String cpfPaciente = sc.nextLine();
            String resultadoPaciente = paciente.verificarPaciente(cpfPaciente);
            if (resultadoPaciente == null) {
                throw new IllegalArgumentException("CPF INVALIDO!");
            }

            //Horarios a serem usados: 10.00, 12.30, 7.00, 8.00, 11.00
            System.out.println("Digite o horario que você deseja");
            double horariosSelecionados = sc.nextDouble();
            sc.nextLine();
            Especialista medicoHorario = Especialista.verificarHorarios(horariosSelecionados);
            if (medicoHorario == null) {
                throw new IllegalArgumentException("Esse horario não esta disponivel");
            }
            System.out.println("Horario disponivel!");

            //Especialistas disponiveis:Dentista, Psicologo, Ortopedista, Cardiologista, Pediatra
            System.out.println("Digite o especialista desejado");
            String especialistaDesejado = sc.nextLine();
            if (medicoHorario.getEspecialidade().equals(especialistaDesejado)) {
                System.out.println("Esse especialista esta disponivel");
                System.out.println("Consulta agendada!");
            } else {
                throw new IllegalArgumentException("O especialista não esta disponivel");
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Digite apenas numers para o horario");
        } catch (Exception e) {
            System.out.println("Ocorreu um erro no sistema");
        }
    }
}