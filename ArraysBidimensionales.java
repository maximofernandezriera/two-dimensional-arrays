public class ArraysBidimensionales {
    
    /**
     * KATA 1: Change two-dimensional array
     * https://www.codewars.com/kata/581214d54624a8232100005f
     * 
     * Función que recibe un array bidimensional de enteros aleatorios.
     * En la diagonal principal:
     * - Todos los enteros negativos deben cambiarse a 0
     * - Los demás deben cambiarse a 1 (Nota: 0 se considera positivo)
     */
    public static int[][] changeTwoDimensionalArray(int[][] array) {
        // CONCEPTO CLAVE: En un array bidimensional, array.length nos da el número de filas
        int size = array.length;
        
        // Recorremos solo la diagonal principal donde fila == columna (en este caso i == i pero si no quisieramos la diagonal tendríamos una j)
        for (int i = 0; i < size; i++) {
            // PUNTO DIDÁCTICO: En la diagonal principal, el índice de fila es igual al de columna
            // Por ejemplo: posiciones [0][0], [1][1], [2][2], etc.
            
            if (array[i][i] < 0) {
                // Si el elemento es negativo, lo cambiamos a 0
                array[i][i] = 0;
            } else {
                // Si es positivo o cero, lo cambiamos a 1
                array[i][i] = 1;
            }
        }
        
        return array;
    }
    
    /**
     * KATA 2: Array Array Array  
     * https://www.codewars.com/kata/57eb936de1051801d500008a
     * 
     * Se recibe un array inicial de 2 valores (x). Se usa para calcular una puntuación:
     * - Si ambos valores son números, la puntuación es la suma de ambos
     * - Si solo uno es número, la puntuación es ese número
     * - Si ninguno es número, la puntuación es 1
     * 
     * Luego se crea un array bidimensional donde cada sub-array tiene longitud igual
     * a la puntuación y está lleno con la puntuación.
     */
    public static int[][] arrayArrayArray(Object[] x) {
        // CONCEPTO CLAVE: Trabajamos con Object[] porque puede contener diferentes tipos
        int score = calculateScore(x);
        
        // Creamos un array bidimensional con 'score' filas
        int[][] result = new int[score][];
        
        // PUNTO DIDÁCTICO: Cada fila del array bidimensional puede tener diferente longitud
        // En este caso, todas tienen la misma longitud (score)
        for (int i = 0; i < score; i++) {
            // Cada sub-array tiene longitud 'score' y se llena con el valor 'score'
            result[i] = new int[score];
            
            // Llenamos cada posición de la fila con el valor score
            for (int j = 0; j < score; j++) {
                result[i][j] = score;
            }
        }
        
        return result;
    }
    
    /**
     * Método auxiliar para calcular la puntuación según las reglas del kata
     */
    private static int calculateScore(Object[] x) {
        boolean firstIsNumber = x[0] instanceof Number;
        boolean secondIsNumber = x[1] instanceof Number;
        
        if (firstIsNumber && secondIsNumber) {
            // Ambos son números: sumamos
            return ((Number) x[0]).intValue() + ((Number) x[1]).intValue();
        } else if (firstIsNumber) {
            // Solo el primero es número
            return ((Number) x[0]).intValue();
        } else if (secondIsNumber) {
            // Solo el segundo es número
            return ((Number) x[1]).intValue();
        } else {
            // Ninguno es número
            return 1;
        }
    }
    
    /**
     * KATA 3: Two-Dimensional Array Operation
     * https://www.codewars.com/kata/60bcef3c4a3ef30015bc05dd
     * 
     * Calcular el producto de todas las sumas de las filas.
     * - La longitud y anchura del array pueden ser diferentes (de 1 a 5)
     * - Todos los enteros están entre 1 y 9
     * 
     * Ejemplo: [[0,4,8,5]] -> 0+4+8+5 = 17 -> producto = 17
     *          [[1,2],[3,4]] -> (1+2)*(3+4) = 3*7 = 21
     */
    public static int twoDimensionalArrayOperation(int[][] array) {
        // CONCEPTO CLAVE: Inicializamos el producto en 1 (elemento neutro de la multiplicación)
        int product = 1;
        
        // PUNTO DIDÁCTICO: Recorremos cada fila del array bidimensional
        // array.length nos da el número de filas
        for (int i = 0; i < array.length; i++) {
            int rowSum = 0;
            
            // CONCEPTO IMPORTANTE: array[i].length nos da el número de columnas de la fila i
            // Esto es crucial porque las filas pueden tener diferentes longitudes
            for (int j = 0; j < array[i].length; j++) {
                rowSum += array[i][j];
            }
            
            // Multiplicamos el producto acumulado por la suma de esta fila
            product *= rowSum;
        }
        
        return product;
    }
    
    /**
     * Método auxiliar para imprimir arrays bidimensionales de forma legible
     * DIDÁCTICO: Muestra cómo recorrer e imprimir arrays 2D
     */
    public static void printArray(int[][] array) {
        System.out.println("Array bidimensional:");
        for (int i = 0; i < array.length; i++) {
            System.out.print("Fila " + i + ": [");
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]);
                if (j < array[i].length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        System.out.println();
    }
    
    /**
     * Método main para probar las tres soluciones
     * DIDÁCTICO: Ejemplos prácticos de uso de arrays bidimensionales
     */
    public static void main(String[] args) {
        System.out.println("=== EJEMPLOS DE ARRAYS BIDIMENSIONALES ===\n");
        
        // EJEMPLO 1: Change two-dimensional array
        System.out.println("1. KATA: Change two-dimensional array");
        System.out.println("   Modifica la diagonal principal: negativos -> 0, otros -> 1");
        
        int[][] matrix1 = {
            {-1, 2, 3},
            {4, -5, 6}, 
            {7, 8, 0}
        };
        
        System.out.println("   Array original:");
        printArray(matrix1);
        
        int[][] result1 = changeTwoDimensionalArray(matrix1);
        System.out.println("   Array modificado (diagonal principal cambiada):");
        printArray(result1);
        
        // EJEMPLO 2: Array Array Array
        System.out.println("2. KATA: Array Array Array");
        System.out.println("   Crea array 2D basado en puntuación calculada");
        
        Object[] input2 = {3, 2}; // Ambos números: 3 + 2 = 5
        int[][] result2 = arrayArrayArray(input2);
        
        System.out.println("   Input: [3, 2] -> Score: 5");
        System.out.println("   Array 2D generado (5x5 lleno de 5s):");
        printArray(result2);
        
        // EJEMPLO 3: Two-Dimensional Array Operation  
        System.out.println("3. KATA: Two-Dimensional Array Operation");
        System.out.println("   Calcula el producto de las sumas de cada fila");
        
        int[][] matrix3 = {
            {1, 2, 3},    // suma = 6
            {4, 5},       // suma = 9  
            {6}           // suma = 6
        };
        // Producto: 6 * 9 * 6 = 324
        
        System.out.println("   Array original:");
        printArray(matrix3);
        
        int result3 = twoDimensionalArrayOperation(matrix3);
        System.out.println("   Sumas por fila: [6, 9, 6]");
        System.out.println("   Producto de sumas: 6 * 9 * 6 = " + result3);
        
        System.out.println("\n=== CONCEPTOS CLAVE APRENDIDOS ===");
        System.out.println("• array.length = número de filas");
        System.out.println("• array[i].length = número de columnas en la fila i");
        System.out.println("• Diagonal principal: posiciones donde fila == columna");
        System.out.println("• Las filas pueden tener diferentes longitudes");
        System.out.println("• Recorrido: for anidados (fila, luego columna)");
    }
}
