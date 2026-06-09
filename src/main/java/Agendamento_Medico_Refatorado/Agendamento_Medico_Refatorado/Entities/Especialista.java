package Agendamento_Medico_Refatorado.Agendamento_Medico_Refatorado.Entities;

import Agendamento_Medico_Refatorado.Entities.Enums.Disponibilidade;

public class Especialista extends Agendamento_Medico_Refatorado.Entities.Paciente {
    private String especialidade;
    private String nome;
    private double horarios;
    private Disponibilidade disponibilidade;

    public static Especialista[] especialistas = {
            new Especialista("José", "Dentista", 12.00),
            new Especialista("Juliana", "Psicologia", 13.00),
            new Especialista("Gilberto", "Terapeuta", 10.00)
    };

    public Especialista(String nome, String especialidade, double horarios) {
        this.especialidade = especialidade;
        this.nome = nome;
        this.horarios = horarios;
        this.disponibilidade = Disponibilidade.APROVADO;
    }

    public Especialista(String nome, String cpf, String especialidade, String nome1, Disponibilidade disponibilidade) {
        super(nome, cpf);
        this.especialidade = especialidade;
        this.nome = nome1;
        this.disponibilidade = disponibilidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public double getHorarios() {
        return horarios;
    }

    public void setHorarios(double horarios) {
        this.horarios = horarios;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String verificarEspecialista(String especialista) {
        String msg = "";
        for (int i = 0; i < especialistas.length; i++) {
            if (especialistas[i].getEspecialidade().equals(especialista)) {
                msg = "Medico encontrado!" + getEspecialidade();
                return msg;
            }
        }
        return msg;
    }

    public static Especialista verificarHorarios(double horario) {
        for (int i = 0; i < especialistas.length; i++) {
            if (especialistas[i].getHorarios() == horario && especialistas[i].disponibilidade == Disponibilidade.APROVADO) {
                return especialistas[i];
            }
        }
        return null;
    }
}
