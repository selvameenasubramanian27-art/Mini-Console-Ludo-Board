import java.util.*;

public class MiniProject1 {
    static int[][] board = {
        {7,6,5},
        {0,8,4},
        {1,2,3}
    };
    static void displayBoard(int p1pos,int p2pos) {
        String[][] matrix=new String[3][3];
        for (int i=0;i<3;i++){
            for (int j=0;j<3;j++){
                int pos=board[i][j];
                if (pos==p1pos && pos==p2pos){
                    if(pos==0 || pos==4){
                    //     matrix[i][j]="B";
                    // }else{
                        matrix[i][j]="P1P2";
                    }
                }
                else if(pos==p1pos){
                    matrix[i][j]="P1";
                }
                else if(pos==p2pos){
                    matrix[i][j]="P2";
                }
                else if(pos==0 || pos==4){
                    matrix[i][j]="B";
                }
                else{
                    matrix[i][j]=""+pos;
                }
            }
        }
        System.out.println("\n       LUDO BOARD");
        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.printf(" %-4s |",matrix[i][j]);
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Player 1 name: ");
        String p1name=sc.nextLine();
        System.out.print("Enter Player 2 name: ");
        String p2name=sc.nextLine();
        int p1pos=0;
        int p2pos=0;
        boolean gameover=false;
        displayBoard(p1pos,p2pos);
        while(!gameover){
            System.out.println("\n"+p1name+"turn");
            System.out.print("Enter dice value (1-3): ");
            int dice=sc.nextInt();
            if (dice>=1 && dice<=3) {
                if(p1pos+dice<=8) {
                    p1pos=p1pos+dice;
                    System.out.println("Player 1 moved to:"+p1pos);
                }else{
                    System.out.println("Cannot cross position 8!");
                }
                if(p1pos==8){
                    displayBoard(p1pos,p2pos);
                    System.out.println(p1name+" WINS!");
                    gameover=true;
                    break;
                }
                if(p1pos==p2pos && p1pos!=0 && p1pos!=4) {
                    System.out.println(p1name+" attacked "+ p2name);
                    p2pos=0;
                }
            }else{
                System.out.println("Invalid number.Chance lost.");
            }
            displayBoard(p1pos,p2pos);
            System.out.println("\n"+p2name+"turn");
            System.out.print("Enter dice value (1-3): ");
            dice=sc.nextInt();
            if(dice>=1 && dice<=3){
                if(p2pos + dice<=8){
                    p2pos=p2pos+dice;
                    System.out.println("Player 2 moved to: " + p2pos);
                }else{
                    System.out.println("Cannot cross position 8!");
                }
                if(p2pos==8){
                    displayBoard(p1pos,p2pos);
                    System.out.println(p2name+" WINS!");
                    gameover=true;
                    break;
                }
                if(p1pos==p2pos && p2pos!=0 && p2pos!= 4) {
                    System.out.println(p2name+" attacked " +p1name);
                    p1pos=0;
                }
            }else{
                System.out.println("Invalid number! Chance lost.");
        }
        displayBoard(p1pos,p2pos);
    }System.out.println("\nGAME OVER!");
}
}