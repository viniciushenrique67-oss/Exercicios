public class AlunosPrincipal {
    public static void main(String[] args) {
        Alunos aluno1 = new Alunos("Carlos Roberto ", 8.5, 9.6, 7.9);
        System.out.println("O aluno " + aluno1.getNome() + "tirou as seguintes notas: ");
        System.out.println(aluno1.getNota1());
        System.out.println(aluno1.getNota2());
        System.out.println(aluno1.getNota3());
        System.out.println("Média do aluno: " + aluno1.calcularMedia());
    }
}
