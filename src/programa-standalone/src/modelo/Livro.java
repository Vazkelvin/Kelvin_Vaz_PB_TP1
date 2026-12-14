
package modelo;

public class Livro {

    private String titulo;
    private String autor;
    private String isbn;

    public Livro(String titulo, String autor, String isbn) {

        if (titulo == null || titulo.isEmpty()) {
            throw new IllegalArgumentException("O título não pode ficar vazio.");
        }

        if (autor == null || autor.isEmpty()) {
            throw new IllegalArgumentException("O autor não pode ficar vazio.");
        }

        if (isbn == null || isbn.isEmpty()) {
            throw new IllegalArgumentException("O ISBN não pode ficar vazio.");
        }

        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
