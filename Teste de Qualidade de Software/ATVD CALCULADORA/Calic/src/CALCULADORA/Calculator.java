package CALCULADORA;

import DECODIFICADOR.Leitor;

public class Calculator{
    private int value;
    private Leitor leitor;
    private CalculoFuctions fuctions;

    public Calculator(String texto){
        leitor = new Leitor(texto);
        this.value = 0;
    }

    public Leitor getLeitor() {
        return leitor;
    }

    public void setLeitor(Leitor leitor) {
        this.leitor = leitor;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
    private void decodificacao(String texto){
        leitor.decodificar(texto);
        leitor.ordenar();
    }

    private int calcular() {
        fuctions = new CalculoFuctions();
        value = leitor.getNumber()[0];
        int ctd = 0;
        for (int i = 1; i < leitor.getNumber().length; i++) {

            if(ctd > 1){
                ctd = 1;
            }
            char op = leitor.getOperadores()[ctd];
            int prox = leitor.getNumber()[i];


            switch (op) {
                case '*':
                    value = fuctions.multiplicar(value, prox);
                    break;
                case '/':
                    value = fuctions.dividir(value, prox);
                    break;
                case '+':
                    value = fuctions.soma(value, prox);
                    break;
                case '-':
                    value = fuctions.subtrair(value, prox);
                    break;
            }
            ctd++;
        }

        return value;
    }


    public int chamada(String texto){
        decodificacao(texto);
        return calcular();
    }
}
