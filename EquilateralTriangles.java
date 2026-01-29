/*
 *Clase de elaboracion de triangulos equilateros
 *
 *Proporciona funciones que elaboran diferentes formas de mostrar triangulos equilateros
 *con diferentes simbolos y formatos
 *
 * @author: Pablo Acedo
 * version: 1.0
 * since 2025-10-27
 */

package trabajoFiguras.prog;


public class EquilateralTriangles {

    /*
     *Proporciona la elaboracion de un triangulo equilatero en la parte izquierda
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */

    public static void leftEquilateralTriangle(int nrows, String simbol) {

        Triangles.leftTriangle(nrows, simbol);
        Triangles.leftInvTriangle(nrows - 1, simbol);
    }



    /*
     *Proporciona la elaboracion de un triangulo equilatero en la parte derecha
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */

    public static void rightEquilateralTriangle(int nrows, String simbol) {

        Triangles.rightTriangle(nrows, simbol);
        Triangles.rightInvTriangle(nrows, simbol, new int[]{1}, 0, 0);
    }


    /*
     *Proporciona la elaboracion de un triangulo equilatero
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */
    public static void equilateralTriangle(int nrows, String simbol) {

        int column = 1;
        for (int i = nrows; i > 0; i--) {

            System.out.print(" ".repeat(i - 1));
            Lines.horizontalLine(column, simbol);
            System.out.println();
            column += 2;
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo equilatero con la posibilidad de añadirle
     * margenes en los lados
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */

    public static void equilateralTriangle(int nrows, String simbol, int paddingLeft, int paddingRight) {

        int column = 1;
        for (int i = nrows; i > 0; i--) {

            System.out.print("".repeat(paddingLeft));
            System.out.print(" ".repeat(i));
            Lines.horizontalLine(column, simbol);
            System.out.print("".repeat(paddingRight));
            System.out.println();
            column += 2;
        }
    }




    /*
     *Proporciona la elaboracion de un triangulo equilatero con la posibilidad de añadirle
     * margenes en los lados y ademas omitirle una lina de este
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     * @param cutLine La fila del triangulo la cual quieres que desaparezca
     */

    public static void equilateralTriangle(int nrows, String simbol, int[] cutLine, int paddingLeft, int paddingRight) {

        int column = 1;
        int spaces = nrows - 1;

        for (int i = 1; i <= nrows; i++) {
            for (int j = 0; j < cutLine.length; j++) {
                if (cutLine[j] == i) {
                    column += 2;
                    spaces--;
                } else {
                    System.out.print("".repeat(paddingLeft));
                    System.out.print(" ".repeat(spaces));
                    Lines.horizontalLine(column, simbol);
                    System.out.print(" ".repeat(paddingRight));
                    System.out.println();
                    column += 2;
                    spaces--;
                }
            }
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo equilatero invertido
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */

    public static void equilateralInvTriangle(int nrows, String simbol) {

        int column = (nrows * 2) - 1;
        for (int i = 0; i < nrows; i++) {

            System.out.print(" ".repeat(i));
            Lines.horizontalLine(column, simbol);
            System.out.println();
            column -= 2;
        }
    }



    /*
     *Proporciona la elaboracion de un triangulo equilatero invertido con la posibilidad de añadirle
     * margenes en los lados
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */

    public static void equilateralInvTriangle(int nrows, String simbol, int paddingLeft, int paddingRight) {

        int column = (nrows * 2) - 1;
        for (int i = 0; i < nrows; i++) {

            System.out.print(" ".repeat(paddingLeft));
            System.out.print(" ".repeat(i));
            Lines.horizontalLine(column, simbol);
            System.out.print(" ".repeat(paddingRight));
            System.out.println();
            column -= 2;
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo equilatero invertido con la posibilidad de añadirle
     * margenes en los lados y ademas omitirle una lina de este
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     * @param cutLine La fila del triangulo la cual quieres que desaparezca
     */

    public static void equilateralInvTriangle(int nrows, String simbol, int[] cutLine, int paddingLeft, int paddingRight) {

        int column = (nrows * 2) - 1;
        int row = 1;
        for (int i = nrows; i > 0; i--) {
            for (int j = 0; j < cutLine.length; j++) {
                if (cutLine[j] == row) {
                    column -= 2;
                    row++;
                } else {
                    System.out.print(" ".repeat(paddingLeft));
                    System.out.print(" ".repeat(nrows));
                    Lines.horizontalLine(column, simbol);
                    System.out.print(" ".repeat(paddingRight));
                    System.out.println();
                    column -= 2;
                    nrows++;
                    row++;
                }
            }
        }
    }
}



