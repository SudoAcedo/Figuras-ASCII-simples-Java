/*
 *Clase de elaboracion de triangulos en diferentes posiciones
 *
 *Proporciona funciones que elaboran diferentes formas de mostrar triangulos con diferentes simbolos y formatos
 *
 * @author: Pablo Acedo
 * version: 1.0
 * since 2025-10-27
 */
package trabajoFiguras.prog;

public class Triangles {
    /*
     *Proporciona la elaboracion de un triangulo en la parte izquierda
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */
    public static void leftTriangle(int nrows, String simbol) {

        for (int i = 0; i <= nrows; i++) {

            System.out.println(simbol.repeat(i));
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo en la parte izquierda con la posibilidad de añadirle
     * margenes en ambos lados del triangulo
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */
    public static void leftTriangle(int nrows, String simbol, int paddingLeft, int paddingRight) {

        for (int i = 1; i <= nrows; i++) {
            System.out.print(" ".repeat(paddingLeft));
            System.out.print(simbol.repeat(i));
            System.out.println(" ".repeat(paddingRight));
            ;
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo en la parte izquierda con la posibilidad de añadirle
     * margenes en los lados y ademas omitirle una lina de este
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     * @param cutLine La fila del triangulo la cual quieres que desaparezca
     */
    public static void leftTriangle(int nrows, String simbol, int[] cutLine, int paddingLeft, int paddingRight) {
        int column = 1;


        for (int i = 1; i <= nrows; i++) {
            for (int j = 0; j < cutLine.length; j++) {
                if (cutLine[j] == i) {
                    column++;
                } else {
                    System.out.print(" ".repeat(paddingLeft));
                    System.out.print(simbol.repeat(column));
                    System.out.println(" ".repeat(paddingRight));
                    column++;
                }
            }
        }

    }

    /*
     *Proporciona la elaboracion de un triangulo invertido en la parte izquierda
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */
    public static void leftInvTriangle(int nrows, String simbol) {

        for (int i = nrows; i > 0; i--) {
            System.out.println(simbol.repeat(i));
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo invertido en la parte izquierda con la posibilidad
     * de añadirle margenes en ambos lados del triangulo
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */
    public static void leftInvTriangle(int nrows, String simbol, int paddingLeft, int paddingRight) {

        for (int i = nrows; i > 0; i--) {
            System.out.print(" ".repeat(paddingLeft));
            System.out.print(simbol.repeat(i));
            System.out.println(" ".repeat(paddingRight));

        }
    }

    /*
     *Proporciona la elaboracion de un triangulo invertido en la parte izquierda con la posibilidad de añadirle
     * margenes en los lados y ademas omitirle una lina de este
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     * @param cutLine La fila del triangulo la cual quieres que desaparezca
     */
    public static void leftInvTriangle(int nrows, String simbol, int[] cutLine, int paddingLeft, int paddingRight) {
        int column = nrows;
        int row = 1;

        for (int i = nrows; i > 0; i--) {
            for (int j = 0; j < cutLine.length; j++) {
                if (cutLine[j] == row) {
                    column--;
                    row++;
                } else {
                    System.out.print(" ".repeat(paddingLeft));
                    System.out.print(simbol.repeat(column));
                    System.out.println(" ".repeat(paddingRight));
                    column--;
                    row++;
                }
            }
        }

    }

    /*
     *Proporciona la elaboracion de un triangulo en la parte derecha
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */
    public static void rightTriangle(int nrows, String simbol) {


        for (int i = 1; i <= nrows; i++) {

            System.out.println(" ".repeat(nrows - i) + simbol.repeat(i));
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo en la parte derecha con la posibilidad de añadirle
     * margenes en ambos lados del triangulo
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */
    public static void rightTriangle(int nrows, String simbol, int paddingLeft, int paddingRight) {

        for (int i = 1; i <= nrows; i++) {
            System.out.print(" ".repeat(paddingLeft));
            System.out.print(" ".repeat(nrows - i) + simbol.repeat(i));
            System.out.println(" ".repeat(paddingRight));
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo en la parte derecha con la posibilidad de añadirle
     * margenes en los lados y ademas omitirle una lina de este
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     * @param cutLine La fila del triangulo la cual quieres que desaparezca
     */
    public static void rightTriangle(int nrows, String simbol, int[] cutLine, int paddingLeft, int paddingRight) {

        int column = 1;


        for (int i = 1; i <= nrows; i++) {
            for (int j = 0; j < cutLine.length; j++) {
                if (cutLine[j] == i) {
                    column++;
                } else {
                    System.out.print(" ".repeat(paddingLeft));
                    System.out.print(" ".repeat(nrows - i) + simbol.repeat(column));
                    System.out.println(" ".repeat(paddingRight));
                    column++;
                }
            }
        }
    }


    /*
     *Proporciona la elaboracion de un triangulo invertido en la parte derecha
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     */
    public static void rightInvTriangle(int nrows, String simbol) {

        for (int i = nrows; i > 0; i--) {

            System.out.println(" ".repeat(nrows - i) + simbol.repeat(i));
        }
    }

    /*
     *Proporciona la elaboracion de un triangulo invertido en la parte derecha con la posibilidad de añadirle
     * margenes en ambos lados del triangulo
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     */
    public static void rightInvTriangle(int nrows, String simbol, int paddingLeft, int paddingRight) {

        for (int i = nrows; i > 0; i--) {
            System.out.print(" ".repeat(paddingLeft));
            System.out.print(" ".repeat(nrows - i) + simbol.repeat(i));
            System.out.println(" ".repeat(paddingRight));
        }
    }

    /*
     *Proporciona la elaboracion de un triangulo invertido en la parte derecha con la posibilidad de añadirle
     * margenes en los lados y ademas omitirle una lina de este
     *
     * @param nrows El numero de filas que tendra el triangulo
     * @param simbol El simbolo por el cual estara compuesta el triangulo
     * @param paddingLeft La cantidad de espacio que habra en el margen izquierdo
     * @param paddingRight La cantidad de espacio que habra en el margen derecho
     * @param cutLine La fila del triangulo la cual quieres que desaparezca
     */
    public static void rightInvTriangle(int nrows, String simbol, int[] cutLine, int paddingLeft, int paddingRight) {

        int column = nrows;
        int fila = 1;


        for (int i = nrows; i > 0; i--) {
            for (int j = 0; j < cutLine.length; j++) {
                if (cutLine[j] == fila) {
                    column--;
                    fila++;
                } else {
                    System.out.print(" ".repeat(paddingLeft));
                    System.out.print(" ".repeat(nrows - i) + simbol.repeat(column));
                    System.out.println(" ".repeat(paddingRight));
                    column--;
                    fila++;
                }
            }
        }
    }
}
