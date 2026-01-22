import java.util.Scanner;
public class Game{
    public static void main(String[] args){
        int t=0;//to count number of ties
        int w=0;//to count number of wins
        int l=0;//to count number of losses
        while (true){
            int n = (int)(Math.random()*3);//to generate a random number
            Scanner take = new Scanner(System.in);
            System.out.println("Get me your response:");
            System.out.println("0.For rock");
            System.out.println("1.For paper");
            System.out.println("2.For sicssor");
            System.out.println("3.To exit");
            int x = take.nextInt();//taking input from player
            if(x>3){
                System.out.println("Try again wrong input");
            }
            else if(x==3){
                System.out.println("THANK YOU FOR PLAYING");
                System.out.println("YOUR RESULT:");
                System.out.println("wins: "+w+" looses "+l+" Draws "+t);
                break;
            }
            else{
                if(n==x){
                    System.out.println("Tie");
                    t++;
                }else if(x==0){
                    if(n==1){
                        System.out.println("You loose against paper");
                        l++;
                    }
                    else{
                        System.out.println("You won against sicssor");
                        w++;
                    }
                }
                else if(x==1){
                    if(n==0){
                        System.out.println("You won against rock");
                        w++;
                    }
                    else{
                        System.out.println("You lost against sicssor");
                        l++;
                    }
                }
                else{
                    if(n==0){
                        System.out.println("You lost against rock");
                        l++;
                    }
                    else{
                        System.out.println("You won against paper");
                        w++;
                    }
                }
            }
        }
    }
}
