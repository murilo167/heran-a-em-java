/
package herança1;

public class Herança1 {

    public static void main(String[] args) {
           Aluno aluno1 = new Aluno();

      
        aluno1.setNome("João Silva");
        aluno1.setIdade(20);
        aluno1.setMatricula("20260001");
        aluno1.setCurso("Engenharia de Software");

        
        System.out.println("Dados do Aluno:");
        System.out.println("Nome: " + aluno1.getNome());
        System.out.println("Idade: " + aluno1.getIdade());
        System.out.println("Matrícula: " + aluno1.getMatricula());
        System.out.println("Curso: " + aluno1.getCurso());
  
    }
    
}
