
package modelo;

public class Exemplar {

    private String codigoPatrimonio;
    private String estadoConservacao;
    private Livro livro;

    public Exemplar(String codigoPatrimonio, String estadoConservacao, Livro livro) {

        if (codigoPatrimonio == null || codigoPatrimonio.isEmpty()) {
            throw new IllegalArgumentException("O código de patrimônio não pode ficar vazio.");
        }

        if (livro == null) {
            throw new IllegalArgumentException("O exemplar precisa estar associado a um livro.");
        }

        this.codigoPatrimonio = codigoPatrimonio;
        this.estadoConservacao = estadoConservacao;
        this.livro = livro;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getEstadoConservacao() {
        return estadoConservacao;
    }

    public Livro getLivro() {
        return livro;
    }
}
