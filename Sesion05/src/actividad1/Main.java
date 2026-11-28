package actividad1;

/** Actividad 1: método genérico imprimirArreglo y su versión sobrecargada. */
public class Main {

    /** Imprime todos los elementos de un arreglo de cualquier tipo de referencia. */
    public static <E> void imprimirArreglo(E[] arregloEntrada) {
        for (E elemento : arregloEntrada) {
            System.out.printf("%s ", elemento);
        }
        System.out.println();
    }

    /**
     * Imprime los elementos que van desde subindiceInferior hasta subindiceSuperior
     * (ambos incluidos) y devuelve cuántos se imprimieron.
     *
     * @throws InvalidSubscriptException si un índice está fuera del arreglo o si
     *         el superior es menor o igual que el inferior
     */
    public static <E> int imprimirArreglo(E[] arregloEntrada, int subindiceInferior, int subindiceSuperior) {
        if (subindiceInferior < 0 || subindiceSuperior >= arregloEntrada.length) {
            throw new InvalidSubscriptException("Subíndice fuera de rango: el arreglo va de 0 a "
                    + (arregloEntrada.length - 1));
        }
        if (subindiceSuperior <= subindiceInferior) {
            throw new InvalidSubscriptException("El subíndice superior debe ser mayor que el inferior");
        }
        int impresos = 0;
        for (int i = subindiceInferior; i <= subindiceSuperior; i++) {
            System.out.printf("%s ", arregloEntrada[i]);
            impresos++;
        }
        System.out.println();
        return impresos;
    }

    /** Llama a la versión sobrecargada y muestra el resultado o el error. */
    private static <E> void probarRango(E[] arreglo, int inferior, int superior) {
        System.out.printf("Índices %d a %d: ", inferior, superior);
        try {
            int cantidad = imprimirArreglo(arreglo, inferior, superior);
            System.out.println("  -> elementos impresos: " + cantidad);
        } catch (InvalidSubscriptException e) {
            System.out.println("InvalidSubscriptException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Integer[] arregloInteger = {1, 2, 3, 4, 5, 6};
        Double[] arregloDouble = {1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7};
        Character[] arregloCharacter = {'H', 'O', 'L', 'A'};

        System.out.println("El arreglo arregloInteger contiene:");
        imprimirArreglo(arregloInteger);
        probarRango(arregloInteger, 1, 4);

        System.out.println("\nEl arreglo arregloDouble contiene:");
        imprimirArreglo(arregloDouble);
        probarRango(arregloDouble, 0, 2);

        System.out.println("\nEl arreglo arregloCharacter contiene:");
        imprimirArreglo(arregloCharacter);
        probarRango(arregloCharacter, 0, 3);

        System.out.println("\nPruebas con subíndices no válidos:");
        probarRango(arregloInteger, -1, 3);
        probarRango(arregloDouble, 2, 7);
        probarRango(arregloCharacter, 2, 2);
        probarRango(arregloCharacter, 3, 1);
    }
}
