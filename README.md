# Matrizes com Java

## 📖 Sobre

Uma biblioteca em Java para realizar operações de Álgebra Linear. O projeto foi criado como uma forma prática de aplicar e estudar os conceitos da disciplina.

## ✨ Funcionalidades

A classe `Matrix` implementa as seguintes operações:

* **Básicas:**
    * Soma e Subtração
    * Multiplicação por escalar
    * Multiplicação de matrizes
* **Estruturais:**
    * Transposição
    * Cálculo do Traço
* **Avançadas:**
    * Cálculo de Determinante (recursivo)
    * Cálculo da Matriz Inversa (via Matriz Adjunta)

## 🚀 Como Usar

Instancie a classe `Matrix` com um array 2D de `double` e utilize os métodos disponíveis.

```java
package Main;

public class Main {
    public static void main(String[] args) {
        // Cria a matriz a partir de um array 2D
        double[][] dados = {{1, 3, 0}, {2, 5, -1}, {0, 1, 2}};
        Matrix a = new Matrix(dados);

        // Calcula e imprime o determinante
        System.out.println("Determinante: " + a.determinante());

        // Calcula e imprime a matriz inversa
        Matrix inversa = a.inverter();
        System.out.println("Matriz Inversa:");
        System.out.println(inversa);
    }
}
