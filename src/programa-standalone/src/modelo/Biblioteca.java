
package modelo;

import java.util.ArrayList;

public class Biblioteca {

    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    private ArrayList<Livro> livros = new ArrayList<>();

    private ArrayList<Exemplar> exemplares = new ArrayList<>();

    public void cadastrarExemplar(Exemplar exemplar) {

        if (exemplar == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um exemplar vazio.");
        }

        exemplares.add(exemplar);
    }
    public boolean exemplarEstaCadastrado(Exemplar exemplar) {
        for (Exemplar atual : exemplares) {
            if (atual.getCodigoPatrimonio()
                    .equals(exemplar.getCodigoPatrimonio())) {
                return true;
            }
        }

        return false;
    }

    public void cadastrarLivro(Livro livro) {

        if (livro == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um livro vazio.");
        }

        livros.add(livro);
    }
    public ArrayList<Exemplar> listarExemplares() {
        return exemplares;
    }


    public ArrayList<Livro> listarLivros() {
        return livros;
    }


    private ArrayList<Membro> membros = new ArrayList<>();

    public void cadastrarMembro(Membro membro) {

        if (membro == null) {
            throw new IllegalArgumentException("Não é possível cadastrar um membro vazio.");
        }

        membros.add(membro);
    }




    public ArrayList<Membro> listarMembros() {
        return membros;
    }

    private ArrayList<Reserva> reservas = new ArrayList<>();

    public boolean registrarReserva(Reserva reserva) {

        if (!livroEstaEmprestado(reserva.getLivro())) {
            return false;
        }

        reservas.add(reserva);

        return true;
    }
    public boolean registrarEmprestimo(Emprestimo emprestimo) {

        // Verifica se o exemplar está cadastrado
        if (!exemplarEstaCadastrado(emprestimo.getExemplar())) {
            return false;
        }

        // Verifica o limite de 3 empréstimos
        int total = contarEmprestimosAtivos(emprestimo.getMembro());

        if (total >= 3) {
            return false;
        }

        // Verifica se o exemplar já está emprestado
        for (Emprestimo atual : emprestimos) {
            if (atual.getExemplar().getCodigoPatrimonio()
                    .equals(emprestimo.getExemplar().getCodigoPatrimonio())
                    && atual.getDataDevolucao() == null) {
                return false;
            }
        }

        emprestimos.add(emprestimo);

        return true;
    }

    public boolean verificarDisponibilidade(Exemplar exemplar) {

        for (Emprestimo atual : emprestimos) {
            if (atual.getExemplar().getCodigoPatrimonio()
                    .equals(exemplar.getCodigoPatrimonio())
                    && atual.getDataDevolucao() == null) {
                return false;
            }
        }

        return true;
    }


    public int contarEmprestimosAtivos(Membro membro) {

        int total = 0;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getMembro().getMatricula().equals(membro.getMatricula())
                    && emprestimo.getDataDevolucao() == null) {
                total++;
            }
        }

        return total;
    }
    public ArrayList<Reserva> listarReservas() {
        return reservas;
    }

    public boolean livroEstaEmprestado(Livro livro) {
        for (Emprestimo atual : emprestimos) {
            if (atual.getExemplar().getLivro().getIsbn()
                    .equals(livro.getIsbn())
                    && atual.getDataDevolucao() == null) {
                return true;
            }
        }
        return false;
    }

}
