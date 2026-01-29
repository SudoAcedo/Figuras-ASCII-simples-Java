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

public class ComplexFigures {


    /*
     *Proporciona la elaboracion de una forma de diamante utilizando diferentes
     * funciones de triangulos equilateros
     *
     * @param nrows El numero de filas que tendra el diamante
     * @param simbol El simbolo por el cual estara compuesta el diamante
     */

    public static void diamond(int nrows, String simbol) {

        EquilateralTriangles.equilateralTriangle(nrows/2, simbol,1,0);
        EquilateralTriangles.equilateralInvTriangle((nrows/2)+1, simbol);


    }


    /*
     *Proporciona la ealboracion de una forma de reloj de arena utilizando diferentes
     * funciones de triangulos equilateros
     *
     * @param nrows El numero de filas que tendra el reloj de arena
     * @param simbol El simbolo por el cual estara compuesta el reloj de arena
     */
    public static void sandTimer(int nrows, String simbol) {

        EquilateralTriangles.equilateralInvTriangle((nrows/2) + 1, simbol);
        EquilateralTriangles.equilateralTriangle((nrows/2)+1, simbol, new int[] {1},0,0);
    }

    /*
     *Proporciona la elaboracion de una forma de casa utilizando diferentes
     * funciones de triangulos equilateros y funciones de cuadrilateros
     *
     * @param nrows El numero de filas que tendra el tejado de la casa
     * @param simbol El simbolo por el cual estara compuesta la casa
     */
    public static void home (int nrows, String simbol){

        EquilateralTriangles.equilateralTriangle(nrows,simbol);
        Quadrilaterals.rectangle(nrows-1, (nrows*2)-3,simbol,1,0 );
    }


    /*
     *Proporciona la elaboracion de una de flecha apuntando hacia abajo utilizando diferentes
     * funciones de triangulos equilateros y funciones de cuadrilateros
     *
     * @param nrows El numero de filas que tendra la flecha hacia abajo
     * @param simbol El simbolo por el cual estara compuesta la flecha hacia abajo
     */
    public static void arrowDown (int nrows, String simbol){
        int anchoTriangulo = (nrows*2)-1;
        int anchoCuadrado = 3;
        int espacioIzq = (anchoTriangulo-anchoCuadrado) /2;
        int espacioDer = espacioIzq;

        Quadrilaterals.square(3, simbol,espacioIzq,espacioDer);
        EquilateralTriangles.equilateralInvTriangle(nrows,simbol);

    }
}




