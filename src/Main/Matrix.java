package Main;

public class Matrix {
    private double[][] dados;
    private int linha;
    private int coluna;

    public Matrix(double[][] dados) {
        if (dados == null || dados.length == 0 || dados[0].length == 0) {
            throw new IllegalArgumentException("Dados da matrix não podem ser nulos");
        }
        this.dados = dados;
        this.linha = dados.length;
        this.coluna = dados[0].length;
    }

    public int getColuna() {
        return coluna;
    }

    public int getLinha() {
        return linha;
    }

    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < this.linha; i++) {
            output.append("[ ");
            for (int j = 0; j < this.coluna; j++) {
                output.append(this.dados[i][j]);
                output.append(" ");
            }
            output.append("]\n");
        }

        return output.toString();
    }

    public Matrix somar(Matrix outra) {
        if (this.linha != outra.getLinha() || this.coluna != outra.getColuna()) {
            throw new IllegalArgumentException("As matrix que deseja soma precisa ser da mesma ordem");
        }


        double[][] resultado = new double[this.linha][this.coluna];

        for (int i = 0; i < this.linha; i++) {
            for (int j = 0; j < this.coluna; j++) {
                resultado[i][j] = this.dados[i][j] + outra.dados[i][j];
            }
        }

        return new Matrix(resultado);
    }

    public Matrix negativo() {

        double[][] nova = new double[this.linha][this.coluna];

        for (int i = 0; i < this.linha; i++) {
            for (int j = 0; j < this.coluna; j++) {
                nova[i][j] = - this.dados[i][j];
            }
        }

        return new Matrix(nova);

    }

    public Matrix multiplicarPorEscalar(double k) {
        double[][] nova = new double[this.linha][this.coluna];

        for (int i = 0; i < this.linha; i++) {
            for (int j = 0; j < this.coluna; j++) {
                nova[i][j] = k * this.dados[i][j];
            }
        }
        return new Matrix(nova);
    }

    public double traco() {

        if (this.linha != this.coluna) {
            throw new IllegalStateException("Não´é uma Matrix quadrada");
        }

        double traco = 0;

        for (int i = 0; i < this.linha ; i++) {
            traco +=  this.dados[i][i];
        }

        return traco;
    }

    public Matrix multiplicar(Matrix outra) {
        if (this.coluna != outra.getLinha()) {
            throw new IllegalArgumentException("O número de colunas da primeira matriz deve" +
                    " ser igual ao número de linhas da segunda");
        }

        double[][] resultado = new double[this.linha][outra.coluna];

        for (int i = 0; i < this.linha; i++) {
            for (int j = 0; j < outra.getColuna(); j++) {
                double soma = 0;
                for(int k = 0; k < this.getColuna(); k++ ) {
                    soma += this.dados[i][k] * outra.dados[k][j];
                }
                resultado[i][j] = soma;
            }
        }

        return new Matrix(resultado);
    }

    public double determinante() {
        if (this.linha != this.coluna) {
            throw new IllegalStateException("O determinante só pode ser calculado para matrizes quadradas.");
        }

        // Caso base: matriz 1x1
        if (this.linha == 1) {
            return this.dados[0][0];
        }

        // Caso base: matriz 2x2
        if (this.linha == 2) {
            return (this.dados[0][0] * this.dados[1][1]) - (this.dados[0][1] * this.dados[1][0]);
        }

        double determinanteTotal = 0;

        for (int j = 0; j < this.linha; j++) {

            Matrix subMatrix = criarSubMatrix(0, j);

            double sinal = Math.pow(-1, j);

            determinanteTotal += sinal * this.dados[0][j] * subMatrix.determinante();
        }

        return determinanteTotal;
    }

    public Matrix inverter() {
        if(this.linha != this.coluna) {
            throw new IllegalStateException("A matrix precisa ser quadrada essa" + this.linha + "X" + this.coluna);
        }
        double determinante = this.determinante();
        if (determinante == 0) {
            throw new ArithmeticException("O determinante da é igual a zero, logo não existe sua inversa.");
        }

        double divisor = 1/determinante;

        Matrix matrizAdj = this.adjunta();

        double[][] dadosInversa = new double[matrizAdj.getLinha()][matrizAdj.getColuna()];

        for (int i = 0; i < matrizAdj.getLinha(); i++) {
            for (int j = 0; j < matrizAdj.getColuna(); j++) {
                dadosInversa[i][j] = divisor * matrizAdj.dados[i][j];
            }
        }
        return new Matrix(dadosInversa);
    }

    private Matrix adjunta() {
        double[][] matrixCofator = new double[this.linha][this.coluna];

        for (int i = 0; i < this.linha; i++) {
            for (int j = 0; j < this.coluna; j++){
                double cofator = Math.pow(-1, i+j) * this.criarSubMatrix(i, j).determinante();
                matrixCofator[i][j] = cofator;
            }
        }

        Matrix cofator = new Matrix(matrixCofator);

        return cofator.transposta();
    }

    public Matrix transposta() {
        double[][] transposta =new double[this.coluna][this.linha];

        for (int i = 0; i < this.linha; i++) {
            for (int j = 0; j< this.coluna; j++) {
                transposta[j][i] = this.dados[i][j];
            }
        }
        return new Matrix(transposta);
    }
    //public void trocarLinhas(int l1, int l2) {}

    //public void multiplicarLinha(int linha, double escalar) {}

    //public void somarLinhas(int linhaAlvo, int linhaFonte, double k) {}

    private Matrix criarSubMatrix(int linhaParaRemover, int colunaParaRemover) {
        int tamanhoSubmatrix = this.linha - 1;
        double[][] dadosSubmatriz = new double[tamanhoSubmatrix][tamanhoSubmatrix];
        int r = 0;
        for (int i = 0; i < this.linha; i++) {
            if (i == linhaParaRemover) {
                continue;
            }
            int c = 0;
            for (int j = 0; j < this.coluna; j++) {
                if (j == colunaParaRemover) {
                    continue;
                }
                dadosSubmatriz[r][c] = this.dados[i][j];
                c++;
            }
            r++;
        }
        return new Matrix(dadosSubmatriz);

    }

}
