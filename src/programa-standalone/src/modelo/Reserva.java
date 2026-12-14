
package modelo;

import java.time.LocalDate;

public class Reserva {

    private Livro livro;
    private Membro membro;
    private LocalDate dataReserva;

    public Reserva(Livro livro, Membro membro, LocalDate dataReserva) {

        if (livro == null) {
            throw new IllegalArgumentException("A reserva precisa de um livro.");
        }

        if (membro == null) {
            throw new IllegalArgumentException("A reserva precisa de um membro.");
        }

        if (dataReserva == null) {
            throw new IllegalArgumentException("A data da reserva não pode ficar vazia.");
        }

        this.livro = livro;
        this.membro = membro;
        this.dataReserva = dataReserva;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDate getDataReserva() {
        return dataReserva;
    }

    public void setDataReserva(LocalDate dataReserva) {
        this.dataReserva = dataReserva;
    }

    public Membro getMembro() {
        return membro;
    }

    public void setMembro(Membro membro) {
        this.membro = membro;
    }
}
