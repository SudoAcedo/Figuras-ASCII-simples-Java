/*
*Clase de elaboracion de lineas
*
*Proporciona funciones que elaboran diferentes formas de mostrar lineas con diferentes simbolos y formatos
*
* @author: Pablo Acedo
* version: 1.0
* since 2025-10-27
*/
package trabajoFiguras.prog;

public class Lines {

    /*
     *Proporciona la elaboracion de una fila horizontal.
     *
     * @param ncolumns El numero de columnas que tendra la fila horizontal
     * @param simbol El simbolo por el cual estara compuesta la linea
     */

    public static void horizontalLine (int ncolumns, String simbol) {

        for (int i = 0; i < ncolumns; i++) {
            System.out.print(simbol);
        }
    }

    /*
     *Proporciona la elaboracion de una fila horizontal.
     *
     * @param ncolumns El numero de columnas que tendra la fila horizontal
     * @param simbol El simbolo por el cual estara compuesta la linea
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */

    public static void horizontalLine (int ncolumns, String simbol, int paddingLeft, int paddingRight) {

        System.out.print(" ".repeat(paddingLeft));
        for (int i = 0; i < ncolumns; i++) {
            System.out.print(simbol);
        }
        System.out.print(" ".repeat(paddingRight));
    }


    /*
     *Proporciona la elaboracion de una fila vertical.
     *
     * @param nrows El numero de filas que tendra la fila vertical
     * @param simbol El simbolo por el cual estara compuesta la linea
     */

    public static void verticalLine (int nrows, String simbol) {

        for (int i = 0; i < nrows; i++) {
            System.out.println(simbol);
        }

    }

    /*
     *Proporciona la elaboracion de una fila vertical.
     *
     * @param nrows El numero de filas que tendra la fila vertical
     * @param simbol El simbolo por el cual estara compuesta la linea
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */

    public static void verticalLine (int nrows, String simbol, int paddingLeft, int paddingRight) {

        for (int i = 0; i < nrows; i++) {
            System.out.println(" ". repeat(paddingLeft)+simbol+" ".repeat(paddingRight));
        }
    }
}