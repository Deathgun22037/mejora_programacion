public class Main {
    /**
     * Ejercicio 1: Escribe un programa que realice las siguientes operaciones:
     * - Inicializa dos variables enteras, una con el valor 5 y otra con el valor 2.
     * - Crea un bucle que se ejecute mientras una variable de control sea menor o igual a 50.
     * - Dentro del bucle, multiplica las dos variables y almacena el resultado en una tercera variable.
     * - Si el resultado es divisible por 3, incrementa la primera variable en 1; de lo contrario, incrementala primera variable en 2.
     * - Incrementa la segunda variable en 1.
     * - Incrementa la variable de control del bucle en 5.
     * - Almacena el resultado de la multiplicación en una variable de almacenamiento temporal y luego asigna ese valor a la variable de resultado.
     * - Al finalizar el bucle, imprime el valor final de la variable de resultado.
     * @param args
     */
    public static void main(String[] args) {
        /**
         * Explicación del código:
         * - Se inicializan dos variables enteras, `valorVariable` con el valor 5 y `valorIncrementador` con el valor 2.
         * - Se crea un bucle `while` que se ejecuta mientras la variable de control `bucle` sea menor o igual a 50.
         * - Dentro del bucle, se multiplica `valorVariable` por `valorIncrementador` y se almacena el resultado en la variable `resultado`.
         * - Se verifica si el resultado es divisible por 3. Si lo es, se incrementa `valorVariable` en 1; de lo contrario, se incrementa en 2.
         * - Se incrementa `valorIncrementador` en 1.
         * - Se incrementa la variable de control `bucle` en 5.
         * - Se almacena el resultado de la multiplicación en una variable temporal `almacenaje` y luego se asigna ese valor a la variable `resultado`.
         * - Al finalizar el bucle, se imprime el valor final de la variable `resultado`.
         */
        int valorVariable = 5;
        int valorIncrementador = 2;
        int resultado = 0;
        int bucle = 1;
        while (bucle <= 50) {
            resultado = valorVariable * valorIncrementador;
            if (resultado % 3 == 0) {
                valorVariable = valorVariable + 1;
            } else {
                valorVariable = valorVariable + 2;
            }
            valorIncrementador = valorIncrementador + 1;
            bucle = bucle + 5;
            int almacenaje = 0;
            almacenaje = resultado;
            resultado = almacenaje;
        }
        System.out.println(resultado);
    }
}
