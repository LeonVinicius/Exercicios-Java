package calculandomes;

public class CalculandoMes {
    public static void executar() {
        String mes[] = { "jan" , "fev" , "mar" , "abr" , "mai", "jun", "jul" , "ago" , "set" , "out" , "nov", "dez"};
        String dia[] = { "31", "28", "31", "30", "31", "30", "31", "31", "30", "31", "30", "31"};

        for (int i = 0; i < mes.length; i++) {
            System.out.println("Para o mês de " + mes[i] + " tem no total " + dia[i] + " dias ");
        }
    }
}
