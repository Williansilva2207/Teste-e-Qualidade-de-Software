package DECODIFICADOR;

public class Leitor {
    private String nome;
    private int[] number;
    private char[] operadores;


    public Leitor(String nome) {
        this.nome = nome;
        this.number = new int[3];
        this.operadores = new char[2];
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int[] getNumber() {
        return number;
    }

    public void setNumber(int[] number) {
        this.number = number;
    }

    public char[] getOperadores() {
        return operadores;
    }

    public void setOperadores(char[] operadores) {
        this.operadores = operadores;
    }

    public void decodificar(String texto) {
        String letra = "";
        int index = 0;
        int opIndex = 0;

        for (int i = 0; i < texto.length(); i++) {
            char aux = texto.charAt(i);

            if (Character.isDigit(aux)) {
                letra += aux;
            } else {
                if (!letra.isEmpty()) {
                    number[index] = Integer.parseInt(letra);
                    letra = "";
                    index++;
                }
                operadores[opIndex] = aux;
                opIndex++;
            }
        }


        if (!letra.isEmpty()) {
            number[index] = Integer.parseInt(letra);
        }
    }
    public void ordenar() {
        boolean troca = false;
        for (int i = 0; i < operadores.length; i++) {
            char opAtual = operadores[i];
            int j = i - 1;


            while (j >= 0 && temMaiorPrioridade(opAtual, operadores[j])) {
                operadores[j + 1] = operadores[j];
                j--;
                troca = true;
            }
            operadores[j + 1] = opAtual;

        }
        if(troca){
            int aux = number[0];
            number[0] = number[number.length - 1];
            number[number.length - 1] = aux;
        }

    }


        private boolean temMaiorPrioridade(char op1, char op2) {

        int prioridade1;
        int prioridade2;

        if (op1 == '*' || op1 == '/') {
            prioridade1 = 2;
        } else {
            prioridade1 = 1;
        }

        if (op2 == '*' || op2 == '/') {
            prioridade2 = 2;
        } else {
            prioridade2 = 1;
        }

        if (prioridade1 > prioridade2) {
            return true;
        } else {
            return false;
        }
    }


}
