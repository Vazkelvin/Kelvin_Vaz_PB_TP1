
package modelo;

import java.time.LocalDate;

public class Emprestimo {

    private Exemplar exemplar;
    private Membro membro;
    private LocalDate dataRetirada;
    private LocalDate prazoDevolucao;
    private LocalDate dataDevolucao;

    public Emprestimo(Exemplar exemplar, Membro membro, LocalDate dataRetirada) {

        if (exemplar == null) {
            throw new IllegalArgumentException("O empréstimo precisa de um exemplar.");
        }

        if (membro == null) {
            throw new IllegalArgumentException("O empréstimo precisa de um membro.");
        }

        if (dataRetirada == null) {
            throw new IllegalArgumentException("A data de retirada não pode ficar vazia.");
        }

        this.exemplar = exemplar;
        this.membro = membro;
        this.dataRetirada = dataRetirada;
        this.prazoDevolucao = dataRetirada.plusDays(14);
    }

    public Membro getMembro() {
        return membro;
    }

    public void setMembro(Membro membro) {
        this.membro = membro;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public void setExemplar(Exemplar exemplar) {
        this.exemplar = exemplar;
    }

    public LocalDate getPrazoDevolucao() {
        return prazoDevolucao;
    }

    public void setPrazoDevolucao(LocalDate prazoDevolucao) {
        this.prazoDevolucao = prazoDevolucao;
    }

    public LocalDate getDataRetirada() {
        return dataRetirada;
    }

    public void setDataRetirada(LocalDate dataRetirada) {
        this.dataRetirada = dataRetirada;
    }

    public void registrarDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }
    public long calcularDiasAtraso() {

        if (dataDevolucao.isAfter(prazoDevolucao)) {
            return java.time.temporal.ChronoUnit.DAYS.between(
                    prazoDevolucao, dataDevolucao);
        }

        return 0;
    }

    public double calcularMulta(double valorPorDia) {
        return calcularDiasAtraso() * valorPorDia;
    }

}
