package TictacToe;

public class Board {

    String [][] gameboard= new String [3][3];
    public Board(){
        gameboard= new String [3][3];
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                gameboard [i][j] =".";
            }
        }
    }

    public void display() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(gameboard [i][j]+" ");
            }
            System.out.println();
        }

    }
}
