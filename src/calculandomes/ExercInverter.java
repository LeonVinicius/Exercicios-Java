package calculandomes;

import javax.swing.JOptionPane;

public class ExercInverter {
    public static void executar() {
        String palavra = JOptionPane.showInputDialog("Digite uma palavra:");
        char[] letras = palavra.toCharArray();

        String palavraInvertida = "";
        for (int i = letras.length - 1; i >= 0; i--) {
            palavraInvertida += letras[i];
        }

        JOptionPane.showMessageDialog(null, 
            "Palavra antes de inverter: \n" + palavra + 
            "\nPalavra invertida: \n" + palavraInvertida);
    }
}
