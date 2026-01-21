package org.bot;

public class Atendimento {

    private int id;

    // 📱 número do usuário (WhatsApp)
    private String numero;

    // 👤 dados do paciente
    private String nome;
    private int idade;
    private String cpf;
    private String dataNascimento;

    // 🏥 atendimento
    private String tipo;
    private String status;

    // ===== GETTERS =====

    public int getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCpf() {
        return cpf;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public String getTipo() {
        return tipo;
    }

    public String getStatus() {
        return status;
    }

    // ===== SETTERS =====

    public void setId(int id) {
        this.id = id;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
