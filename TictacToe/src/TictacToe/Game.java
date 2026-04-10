package TictacToe;
import java.util.Scanner;
public class Game {
    Scanner sc = new Scanner(System.in);
    int a,b;
    Board b1= new Board();
    Player p1= new Player("Jadu", "X");
    Player p2= new Player("Yoda", "O");
  boolean move= true;
    public int check(Board b1)
    {
        for(int i=0;i<3;i++){
            if(b1.gameboard[i][0]==b1.gameboard[i][1] && b1.gameboard[i][1]==b1.gameboard[i][2] && b1.gameboard[i][2]==b1.gameboard[i][0]){
                if(b1.gameboard[i][0]== p1.Symbol){
                    System.out.println(p1.name + "Wins");
                     return 1;
                }
                else if(b1.gameboard[i][0]== p2.Symbol){
                    System.out.println(p2.name + "Wins");
                    return 2;
                }
                else if(b1.gameboard[i][0]== ".") {
                    return 3;
                }
                else{
                    System.out.println("Draw");
                     return 4;

                }
            }
        }
        for(int i=0;i<3;i++){
            if(b1.gameboard[0][i]==b1.gameboard[1][i] && b1.gameboard[1][i]==b1.gameboard[2] [i]&& b1.gameboard[2][i]==b1.gameboard[0][i]){
                if(b1.gameboard[0][i]== p1.Symbol){
                    System.out.println(p1.name + " Wins");
                    return 1;
                }
                else if(b1.gameboard[0][i]== p2.Symbol){
                    System.out.println(p2.name + " Wins");
                    return 2;

                }
                else if(b1.gameboard[0][i]== ".") {
                    return 3;
                }
                else{
                    System.out.println("Draw");
                    return 4;

                }
            }
        }
        if (b1.gameboard[0][0] == b1.gameboard[1][1] &&
                b1.gameboard[1][1] == b1.gameboard[2][2] &&
                b1.gameboard[2][2] == b1.gameboard[0][0]) {
            if (b1.gameboard[1][1] == p1.Symbol) {
                System.out.println(p1.name + " Wins");
                return 1;

            } else if (b1.gameboard[1][1] == p2.Symbol) {
                System.out.println(p2.name + " Wins");
                return 2;

            }else if(b1.gameboard[1][1]== ".") {
                return 3;
            }
            else {
                System.out.println("Draw");
                return 4;

            }
        }
        else if(b1.gameboard[0][2] == b1.gameboard[1][1] &&
                b1.gameboard[1][1] == b1.gameboard[2][0] &&
                b1.gameboard[2][0] == b1.gameboard[0][2]) {
            if (b1.gameboard[1][1] == p1.Symbol) {
                System.out.println(p1.name + " Wins");
                return 1;

            } else if (b1.gameboard[1][1] == p2.Symbol) {
                System.out.println(p2.name + " Wins");
                return 2;
            }else if(b1.gameboard[1][1]== ".") {
                return 3;
            }
            else {
                System.out.println("Draw");
                return 4;

            }
        }
        return 0;
    }
public void start() {
    int iter=0;
    while (iter<9) {
        if(move==true) {
            System.out.println("Welcome " + p1.name);
            System.out.println("Make a move");
            System.out.println("Enter co-ordinates row");
            a = sc.nextInt();
            System.out.println("Enter co-ordinates column");
            b = sc.nextInt();
            if (b1.gameboard[a - 1][b - 1] == p2.Symbol) {
                System.out.println("Not legal, Enter a legal Move");
            }
            else if(b1.gameboard[a - 1][b - 1] == p1.Symbol){
                System.out.println("You've Already Taken This Space");
            }
            else {
                b1.gameboard[a - 1][b - 1] = p1.Symbol;
                b1.display();
                check(b1);
                if( check(b1)==1||check(b1)==2||check(b1)==4){
                    break;
                }
              else {
                    move = false;
                    iter++;
                }
            }
        }
        else if(move==false){
            System.out.println("Welcome " + p2.name);
            System.out.println("Make a move");
            System.out.println("Enter co-ordinates row");
            a = sc.nextInt();
            System.out.println("Enter co-ordinates column");
            b = sc.nextInt();
            if (b1.gameboard[a - 1][b - 1] == p1.Symbol) {
                System.out.println("Not legal, Enter a legal Move");
            }
            else if(b1.gameboard[a - 1][b - 1] == p2.Symbol){
                System.out.println("You've Already Taken This Space");
            }
            else {
                b1.gameboard[a - 1][b - 1] = p2.Symbol;
                b1.display();
                check(b1);
                if( check(b1)==1||check(b1)==2||check(b1)==4){
                    break;
                }
                else {
                    move = true;
                    iter++;
                }

            }
        }
    }
}

}
