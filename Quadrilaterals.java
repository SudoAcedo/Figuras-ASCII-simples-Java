/*
 *Clase de elaboracion de cuadrilateros
 *
 *Proporciona funciones que elaboran diferentes formas de mostrar cuadrados y rectangulos
 * con diferentes simbolos y formatos
 *
 * @author: Pablo Acedo
 * version: 1.0
 * since 2025-10-27
 */

package trabajoFiguras.prog;

public class Quadrilaterals {

    /*
     *Proporciona la elaboracion de un cuadrado.
     *
     * @param nrows El numero de filas que tendra la figura
     * @param simbol El simbolo por el cual estara compuesta la figura
     */

    public static void square (int nrows, String simbol) {

        for (int i = 0; i < nrows; i++) {
            Lines.horizontalLine(nrows,simbol);
            System.out.println();
        }
    }


    /*
     *Proporciona la elaboracion de un cuadrado.
     *
     * @param nrows El numero de filas que tendra la figura
     * @param simbol El simbolo por el cual estara compuesta la figura
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */

    public static void square (int nrows, String simbol, int paddingLeft, int paddingRight) {

        for (int i = 0; i < nrows; i++) {
            System.out.print(" ".repeat(paddingLeft));
            Lines.horizontalLine(nrows, simbol);
            System.out.print(" ".repeat(paddingRight));
            System.out.println();
        }
    }


    /*
     *Proporciona la elaboracion de un rectangulo.
     *
     * @param nrows El numero de filas que tendra la figura
     * @param ncolumns El numero de filas que tendra la figura
     * @param simbol El simbolo por el cual estara compuesta la figura
     */

    public static void rectangle (int nrows, int ncolumns ,String simbol) {

        for (int i = 0; i < nrows; i++) {
            Lines.horizontalLine(ncolumns, simbol);
            System.out.println();
        }


    }


    /*
     *Proporciona la elaboracion de un rectangulo.
     *
     * @param nrows El numero de filas que tendra la figura
     * @param ncolumns El numero de filas que tendra la figura
     * @param simbol El simbolo por el cual estara compuesta la figura
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */
    public static void rectangle (int nrows, int ncolumns ,String simbol, int paddingLeft, int paddingRight) {

        for (int i = 0; i < nrows; i++) {
            System.out.print(" ".repeat(paddingLeft));
            Lines.horizontalLine(ncolumns, simbol);
            System.out.print(" ".repeat(paddingRight));
            System.out.println();
        }


    }
}
