package Agendamento_Medico_Refatorado.Entities;

public class Paciente  {
    protected String nome;
    private String cpf;
    public static Paciente [] pacientes = {
        new Paciente("Rafael","473.928.150-41"),
        new Paciente("João Vitor", "829.104.730-52" ),
        new Paciente("Gabriel", "105.837.420-98")
    };

    public Paciente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    public Paciente() {

    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String verificarPaciente(String cpf) {
        for (int i = 0; i<pacientes.length; i++) {
            if (pacientes[i].getCpf().equals(cpf)) {
                return pacientes[i].nome;
            }
        }
        return null;
    }
    @Override
    public String toString() {
        return "Paciente: "+ nome + " Cpf: "+cpf;
    }
}
