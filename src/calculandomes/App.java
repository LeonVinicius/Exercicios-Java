package calculandomes;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {
        String menu = """
                Escolha um exercício:
                1 - Meses e dias
                2 - Ordenação e preenchimento
                3 - Inverter palavra
                """;

        int escolha = Integer.parseInt(JOptionPane.showInputDialog(menu));

        switch (escolha) {
            case 1 -> CalculandoMes.executar();
            case 2 -> ExercOrdenacao.executar();
            case 3 -> ExercInverter.executar();
            default -> System.out.println("Opção inválida!");
        }
    }
}
