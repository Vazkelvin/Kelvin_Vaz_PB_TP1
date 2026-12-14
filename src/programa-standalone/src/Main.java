
import modelo.*;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", "123456");

        Aluno aluno = new Aluno("Kelvin", "12345");

        Exemplar ex1 = new Exemplar("001", "Bom", livro);
        Exemplar ex2 = new Exemplar("002", "Bom", livro);
        Exemplar ex3 = new Exemplar("003", "Bom", livro);
        Exemplar ex4 = new Exemplar("004", "Bom", livro);

        // Cadastro do livro e dos exemplares
        biblioteca.cadastrarLivro(livro);

        biblioteca.cadastrarExemplar(ex1);
        biblioteca.cadastrarExemplar(ex2);
        biblioteca.cadastrarExemplar(ex3);
        biblioteca.cadastrarExemplar(ex4);

        // Criação dos empréstimos
        Emprestimo emp1 = new Emprestimo(ex1, aluno, LocalDate.now());
        Emprestimo emp2 = new Emprestimo(ex2, aluno, LocalDate.now());
        Emprestimo emp3 = new Emprestimo(ex3, aluno, LocalDate.now());
        Emprestimo emp4 = new Emprestimo(ex4, aluno, LocalDate.now());

        // Teste do limite de empréstimos
        System.out.println(biblioteca.registrarEmprestimo(emp1));
        System.out.println(biblioteca.registrarEmprestimo(emp2));
        System.out.println(biblioteca.registrarEmprestimo(emp3));
        System.out.println(biblioteca.registrarEmprestimo(emp4));

        // Teste de empréstimo do mesmo exemplar
        Emprestimo emp5 = new Emprestimo(ex1, aluno, LocalDate.now());
        System.out.println(biblioteca.registrarEmprestimo(emp5));

        // Devolução com 5 dias de atraso
        emp1.registrarDevolucao(emp1.getPrazoDevolucao().plusDays(5));

        // Novo empréstimo após devolução
        Emprestimo emp6 = new Emprestimo(ex1, aluno, LocalDate.now());
        System.out.println(biblioteca.registrarEmprestimo(emp6));

        // Verificação de disponibilidade
        System.out.println(biblioteca.verificarDisponibilidade(ex1));
        System.out.println(biblioteca.verificarDisponibilidade(ex2));

        // Listagem de livros
        for (Livro livroCadastrado : biblioteca.listarLivros()) {
            System.out.println(livroCadastrado.getTitulo());
        }

        // Listagem de exemplares
        for (Exemplar exemplar : biblioteca.listarExemplares()) {
            System.out.println(exemplar.getCodigoPatrimonio());
        }

        // Cadastro de membros
        Professor professor = new Professor("Carlos", "22222");
        Funcionario funcionario = new Funcionario("Mariana", "33333");

        biblioteca.cadastrarMembro(aluno);
        biblioteca.cadastrarMembro(professor);
        biblioteca.cadastrarMembro(funcionario);

        // Listagem de membros
        for (Membro membro : biblioteca.listarMembros()) {
            System.out.println(membro.getNome());
        }

        // Teste de reservas
        Reserva reserva = new Reserva(livro, aluno, LocalDate.now());
        System.out.println(biblioteca.registrarReserva(reserva));

        Livro livro2 = new Livro("O Alienista", "Machado de Assis", "654321");

        Reserva reserva2 = new Reserva(livro2, aluno, LocalDate.now());
        System.out.println(biblioteca.livroEstaEmprestado(livro2));
        System.out.println(biblioteca.registrarReserva(reserva2));

        // Listagem de reservas
        for (Reserva r : biblioteca.listarReservas()) {
            System.out.println(r.getLivro().getTitulo());
        }

        // Teste de multa
        System.out.println("Dias de atraso: " + emp1.calcularDiasAtraso());
        System.out.println("Multa: R$ " + emp1.calcularMulta(2.00));

        // Teste de cadastro de exemplares
        System.out.println(biblioteca.exemplarEstaCadastrado(ex1));

        Exemplar ex5 = new Exemplar("005", "Bom", livro);
        System.out.println(biblioteca.exemplarEstaCadastrado(ex5));
        try {
            Livro livroTeste = new Livro("", "Machado de Assis", "123");
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }

        try {
            biblioteca.cadastrarMembro(null);
        } catch (IllegalArgumentException erro) {
            System.out.println("Erro: " + erro.getMessage());
        }


    }
}
