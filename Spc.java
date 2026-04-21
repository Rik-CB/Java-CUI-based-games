import java.util.*;
public class Spc
{
    public static void SPC()
    {
        Scanner sc  = new Scanner(System.in);
        System.out.println("How many rounds do you want to play?");
        int rounds = sc.nextInt();
        for(int i=1;i<=rounds;i++)
        {
            System.out.println("To  type 'Stone' you have to type 3 , 'Paper'you have to type 2 and 'Scissors'you have to type 1");
            System.out.println("Enter your Value");
            int u = sc.nextInt();//value of user
            if(u==3)
            {
                System.out.println("You gave stone");
                System.out.println("    __                  ");
                System.out.println("  /    \\                ");
                System.out.println("  |    |                ");
                System.out.println("  \\ __ /                   ");
            }
            else if(u==2)
            {
                System.out.println("You gave paper");
                System.out.println("  __________    ");
                System.out.println(" |          |                     ");
                System.out.println(" |          |       ");
                System.out.println(" |          |       ");
                System.out.println(" |          |       ");
                System.out.println(" |          |       ");
                System.out.println(" |__________|       ");
            }
            else if(u==1)
            {
                System.out.println("You gave scissors"); 
                System.out.println(" ^       ^                ");
                System.out.println(" \\\\   //                  ");
                System.out.println("  \\\\ //                   ");
                System.out.println("   (o)                  ");
                System.out.println("  // \\\\                ");
                System.out.println("(0)   (0)                   ");
            }
            char S=3 , p=2 , si=1;
            //int S=3 , p=2 , si=1;
            char cs;//computer value in Character
            char cu;//user value in user
            if (S<1 || p<1 || si<1 && S>3 || p>3 || si>3)//value checking
            {
                System.out.println("Give value between 1-3,3 is Stone , 2 is paper and 1 is scissors ");
            }
            else
            {
                int max = 3,min = 1 ;
                int range = max - min +1;
                int c = (int)((Math.random()*range)+min);//opponent in this case computer int S=3 , p=2 , si=1;
                if(c==3)
                {
                    cs=S;       
                    System.out.println("Computer gives : Stone");
                    System.out.println("    __                  ");
                    System.out.println("  /    \\                ");
                    System.out.println("  |    |                ");
                    System.out.println("  \\ __ /                   ");

                }
                else if (c==2)
                {
                    cs=p;
                    System.out.println("Computer gives : Paper");
                    System.out.println("  __________    ");
                    System.out.println(" |          |                     ");
                    System.out.println(" |          |       ");
                    System.out.println(" |          |       ");
                    System.out.println(" |          |       ");
                    System.out.println(" |          |       ");
                    System.out.println(" |__________|       ");
                }
                else
                {
                    cs=si;
                    System.out.println("Computer gives : Scissors");
                    System.out.println(" ^       ^                ");
                    System.out.println(" \\\\   //                  ");
                    System.out.println("  \\\\ //                   ");
                    System.out.println("   (0)                  ");
                    System.out.println("  // \\\\                ");
                    System.out.println("(0)   (0)                   ");
                }   
                int pc = 0;

                int pu = 0;
                char ws;//value of winner status  
                int stage = 0;

                if(u==p && c==S || u==si && c==p || u==S && c==si)
                {
                    pu = pu+1;   
                }
                else if (si<S || S>p || p>si)
                {
                    pc = pc+1;          
                }
                else
                {
                    pu = 0;
                    pc = 0;
                }

                stage =stage +1;
                System.out.println("Result of Stage : "+stage);
                System.out.println("Score of user = "+pu);
                System.out.println("Score of computer = "+pc);

                if(pc>pu)//creating final result
                {
                    System.out.println("Computer is winner");
                }
                else if(pu>pc)
                {
                    System.out.println("User is winner");
                }
                else
                {
                    System.out.println("It is tie");
                }    
            }
        }
    }//end of main
}//end of class
