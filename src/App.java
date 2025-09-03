import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println();
        var scanner=new Scanner (System.in);

        System.out.println("Ingresa el numero de filas: ");
        var tamano=scanner.nextInt(); //Numero filas
        int [][] board = new int[tamano][]; //Se define la primera dimension (filas)

        //For que pide cuantas columnas tendrá esa fila
        for (int row = 0; row < board.length; row++) { //Recorriendo cada fila del tablero
            
            System.out.printf("Ingrese el numero de columnas de la fila %d: ",
                (row+1));
            
            tamano=scanner.nextInt();
            
            board[row]=new int[tamano]; //Se define el tamaño del Array de la segunda dimension (columnas)
            
            //For que llena esas columnas con valores
            for (int column = 0; column < board[row].length; column++) {//Recorriendo las columnas de la fila del tablero
                
                System.out.printf("Ingrese el tamano para la fila %d, columna %d: ",
                    (row+1),(column+1));
                
                    board [row][column]=scanner.nextInt();//Asignar el valor del teclado a la fila, columna del tablero
            }
        }

        scanner.close();

        //Imprimir el array creado anteriormente

        //For para imprimir todo como una tabla
        System.out.println("");
        System.out.println("=== Contenido del tablero ===");
        
        for (int row = 0; row < board.length; row++) {//Recorro cada fila del tablero
            //System.out.println(board[i].length);
            for (int column=0; column<board[row].length; column++){//Recorro cada columna de la fila del tablero
                System.out.print(board[row][column]+" ");//Imprimir el contenido de esa fila, columna
            }
            System.out.println();
        }
        System.out.println(board[2][2]);
    }
}