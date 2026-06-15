package model;

public class Consulta {

    private int id;
    private int clienteId;
    private String dataConsulta;
    private String horario;
    private String observacao;

    public Consulta() {}

    public Consulta(int id, int clienteId, String dataConsulta, String horario, String observacao) {
        this.id = id;
        this.clienteId = clienteId;
        this.dataConsulta = dataConsulta;
        this.horario = horario;
        this.observacao = observacao;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getClienteId() { return clienteId; }
    public void setClienteId(int clienteId) { this.clienteId = clienteId; }

    public String getDataConsulta() { return dataConsulta; }
    public void setDataConsulta(String dataConsulta) { this.dataConsulta = dataConsulta; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}
