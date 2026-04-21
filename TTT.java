import java.util.*;
public class TTT 
{
    public static String n[] ={"1","2","3","4","5","6","7","8","9"};
    public static void p2()
    {
        Scanner sc = new Scanner(System.in);
        String p2 ="";
        int flag=0,p=-1;
        for(int y=1;y<=3;y++)
        {
            System.out.println("Player 2 [O] enter your position");
            p2=sc.next();
            for(int i=0;i<9;i++)
            {
                if(n[i].equals(p2))
                {
                    flag++;
                    p=i;
                }
            }
            if(flag == 1)
            {
                n[p]="O";
            }
            int n1=0;
            for(int i = 1;i<=3;i++)
            {
                for(int j=1;j<=3;j++)
                {
                    System.out.print(n[n1]+" ");
                    n1++;
                }
                System.out.println();
            }
            break;
        }
    }

    public static void p1()
    {
        Scanner sc = new Scanner(System.in);
        String p1 ="";
        int flag=0,p=-1;
        for(int y=1;y<=3;y++)
        {
            System.out.println("Player 1 [X] enter your position");
            p1=sc.next();
            for(int i=0;i<9;i++)
            {
                if(n[i].equals(p1))
                {
                    flag++;
                    p=i;
                }
            }
            if(flag == 1)
            {
                n[p]="X";
            }
            int n1=0;
            for(int i = 1;i<=3;i++)
            {
                for(int j=1;j<=3;j++)
                {
                    System.out.print(n[n1]+" ");
                    n1++;
                }
                System.out.println();
            }
            break;
        }
         
    }

    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        for(int i=0;i<9;i++)//printing
        {
            System.out.print(n[i]+ " ");
            if(n[i]=="3" || n[i]=="6" || n[i]=="9")
            {
                System.out.println();
            }
        }

        for(int y=1;y<=8;y++)
        {
            if(y==1 || y==3 || y==5 || y==7)
            {
                p1();
            }
            else
            {
                p2();
            }
        }
        for(int i=0;i<9;i++)
        {
            if(n[0].equals("X") && n[3].equals("X") && n[6].equals("X") || n[1].equals("X")&&n[4].equals("X")&&n[7].equals("X") || n[2].equals("X")&&n[5].equals("X")&&n[8].equals("X") )// |||
            {
                System.out.println(" 👑 Player 1 [X] Wins 👑");
                break;
            }
            else if(n[0].equals("X") && n[1].equals("X") && n[2].equals("X") || n[3].equals("X")&&n[4].equals("X")&&n[5].equals("X") || n[6].equals("X")&&n[7].equals("X")&&n[8].equals("X") )// ---
            {
                System.out.println(" 👑 Player 1 [X] Wins 👑");    
                break;
            }
            else if(n[0].equals("X") && n[4].equals("X") && n[8].equals("X") || n[6].equals("X")&&n[4].equals("X")&&n[2].equals("X") )// X
            {
                System.out.println(" 👑 Player 1 [X] Wins 👑");
                break;
            }
            if(n[0].equals("O") && n[3].equals("O") && n[6].equals("O") || n[1].equals("O")&&n[4].equals("O")&&n[7].equals("O") || n[2].equals("O")&&n[5].equals("O")&&n[8].equals("O") )// |||
            {
                System.out.println(" 👑 Player 2 [O] Wins 👑");
                break;
            }
            else if(n[0].equals("O") && n[1].equals("O") && n[2].equals("O") || n[3].equals("O")&&n[4].equals("O")&&n[5].equals("O") || n[6].equals("O")&&n[7].equals("O")&&n[8].equals("O") )// ---
            {
                System.out.println(" 👑 Player 2 [O] Wins 👑");    
                break;
            }
            else if(n[0].equals("O") && n[4].equals("O") && n[8].equals("O") || n[6].equals("O")&&n[4].equals("O")&&n[2].equals("O") )// X
            {
                System.out.println(" 👑 Player 2 [O] Wins 👑");
                break;
            }
            else
            {
                System.out.println("No one won the match");
                break;
            }
        }
    }
}