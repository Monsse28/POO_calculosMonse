
public class Calculos {

    /**
     * *
     * Calcula la sumatoria de los numeros entre "x" a "y", incluyendolas
     *
     * @param x
     * @param y
     * @return sumatoria
     */
    int sumarSerie(int x, int y) {
        int suma=0;
        for(int i =x, i<y; i++)
            suma=suma+i;
        return suma;
    }

    /**
     * *
     * Calcula el valor absoluto de un numero
     *
     * @param num
     * @return valor absoluto
     */
    float absoluto(float num) {
        float res=Math-abs(num);
        return res;
    }

    /**
     * *
     * Cuenta las vocales en una frase
     *
     * @param texto
     * @return cantidad de vocales
     */
    int vocales(String texto) {
          if (texto == null) return 0;
    int count = 0;
    for (char c : texto.toLowerCase().toCharArray()) {
        if ("aeiouáéíóú".indexOf(c) != -1) count++;
    }
    return count;

    }

    /**
     * *
     * Invierte el orden de las letras en cada palabra, pero no altera el orden
     * de las palabras
     *
     * @param texto
     * @return texto invertida
     */
    String invertir(String texto) {
      String invertir(String texto) {
    return Arrays.stream(texto.split(" "))
                 .map(p -> new StringBuilder(p).reverse().toString())
                 .collect(Collectors.joining(" "));
}

    }

}
