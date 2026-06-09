package Agendamento_Medico_Refatorado.Entities.Enums;

public enum Disponibilidade {
    APROVADO ("Aprovado..."),
    RECUSADO ("Recusado...");

    private String msg;

    Disponibilidade (String msg) {
        this.msg = msg;
    }

    public String getMsg() {
        return msg;
    }
}
