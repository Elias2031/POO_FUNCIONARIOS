import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new FuncionarioCLT("Ana",   "111.111.111-11", 4000.00));
        funcionarios.add(new FuncionarioPJ ("Bruno", "222.222.222-22", 7000.00));
        funcionarios.add(new FuncionarioComissionado("Carla","333.333.333-33", 3000.00, 800.00));

        for (Funcionario f : funcionarios) {
            System.out.printf("%-10s | Salário: R$ %.2f%n", f.getNome(), f.calcularSalario());
        }
    }
}
