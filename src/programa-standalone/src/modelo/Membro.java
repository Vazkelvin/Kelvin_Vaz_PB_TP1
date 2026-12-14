
package modelo;

public abstract class Membro {

    private String nome;
    private String matricula;

    public Membro(String nome, String matricula) {

        if (nome == null || nome.isEmpty()) {
            throw new IllegalArgumentException("O nome do membro não pode ficar vazio.");
        }

        if (matricula == null || matricula.isEmpty()) {
            throw new IllegalArgumentException("A matrícula não pode ficar vazia.");
        }

        this.nome = nome;
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
}
