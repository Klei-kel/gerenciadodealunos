
package modelo;

public class Aluno {
    private String ra;
    private String nome;
    private String endereco;
    private String telefone;
    private String email;
    private String curso;

    public Aluno(String ra, String nome, String endereco, String telefone, String email, String curso) {
        this.ra = ra;
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;
        this.curso = curso;
    }

    public Aluno() {}

    public String getRa() { return ra; }
    public void setRa(String ra) { this.ra = ra; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    @Override
    public String toString() {
        return "Aluno [RA=" + ra + ", Nome=" + nome + "]";
    }
}
