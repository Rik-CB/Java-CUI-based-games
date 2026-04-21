import java.util.*;
public class Hand_Cricket
{
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        int max = 6,min = 1 ;
        int range=0;
        int c=0;
        System.out.println("Welcome to play Hand Cricket in JAVA ");
        try 
        {
            Thread.sleep(4000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("\u000C");
        System.out.println("How many rounds do you want to play ?");
        int r=sc.nextInt();//how may rounds to play
        int u=0;//value assigned for user
        int cu=0;//calculating the score of user
        System.out.println("\u000C");
        for(int i=1;i<=r;i++)
        {
            System.out.println("Enter the number you want to score");
            u=sc.nextInt();//value of user
            if(u==1)
            {
                System.out.println("                     __                               ");
                System.out.println("                    |  |                               ");
                System.out.println("                    |..|                               ");
                System.out.println("                    |  |                               ");
                System.out.println("                    |  |                               ");
                System.out.println("                    |  |________                                 ");
                System.out.println("                 __ |  :  |  |  :                      ");
                System.out.println("                |..|:  :  |  |  :                       ");
                System.out.println("                |  |:  :  |  |  :                    ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(u==2)
            {
                System.out.println("                     __ __                              ");
                System.out.println("                    |  |  |                             ");
                System.out.println("                    |..|..|                             ");
                System.out.println("                    |  |  |                             ");
                System.out.println("                    |  |  |                             ");
                System.out.println("                  __|  |  |__ __                                 ");
                System.out.println("                 /..|  :  :  |  :                      ");
                System.out.println("                /  /:  :  :  |  :                       ");
                System.out.println("                |  |:  :  :  |  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(u==3)
            {
                System.out.println("                     __ __ __                             ");
                System.out.println("                    |  |  |  |                           ");
                System.out.println("                    |..|..|..|                             ");
                System.out.println("                    |  |  |  |                           ");
                System.out.println("                    |  |  |  |                           ");
                System.out.println("                  __|  |  |  |__                                 ");
                System.out.println("                 /..|  :  :  |  :                      ");
                System.out.println("                /  /:  :  :  |  :                       ");
                System.out.println("                |  |:  :  :  |  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(u==4)
            {
                System.out.println("                        __                              ");
                System.out.println("                     __|  |__                          ");
                System.out.println("                    |..|..|  |                           ");
                System.out.println("                    |  |  |..|__                         ");
                System.out.println("                    |  |  |  |..|                         ");
                System.out.println("                  __|  |  |  :  |                               ");
                System.out.println("                 /..|  :  :  :  :                      ");
                System.out.println("                /  /:  :  :  :  :                       ");
                System.out.println("                |  |:  :  :  :  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(u==5)
            {
                System.out.println("                        __                              ");
                System.out.println("                     __|  |__                          ");
                System.out.println("                    |..|..|  |                           ");
                System.out.println("                    |  |  |..|__                         ");
                System.out.println("                    |  |  |  |..|                         ");
                System.out.println("                 __ |  |  |  :  |                               ");
                System.out.println("                |..||  :  :  :  :                      ");
                System.out.println("                |  |:  :  :  :  :                       ");
                System.out.println("                |  |:  :  :  :  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(u==6)
            {
                System.out.println("      ---    ");
                System.out.println("     |    )  ");
                System.out.println("     |     ) ");
                System.out.println("     |    )  ");
                System.out.println("    /    /    ");
                System.out.println("   /    /    ");
                System.out.println("  /    /                  ");
                System.out.println(" /    /----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
            }

            range = max - min +1;
            c = (int)((Math.random()*range)+min);//generating the value for computer
            System.out.println("Computer gave "+c);
            if(c==1)
            {
                System.out.println("                     __                               ");
                System.out.println("                    |  |                               ");
                System.out.println("                    |..|                               ");
                System.out.println("                    |  |                               ");
                System.out.println("                    |  |                               ");
                System.out.println("                    |  |________                                 ");
                System.out.println("                 __ |  :  |  |  :                      ");
                System.out.println("                |..|:  :  |  |  :                       ");
                System.out.println("                |  |:  :  |  |  :                    ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(c==2)
            {
                System.out.println("                     __ __                              ");
                System.out.println("                    |  |  |                             ");
                System.out.println("                    |..|..|                             ");
                System.out.println("                    |  |  |                             ");
                System.out.println("                    |  |  |                             ");
                System.out.println("                  __|  |  |__ __                                 ");
                System.out.println("                 /..|  :  :  |  :                      ");
                System.out.println("                /  /:  :  :  |  :                       ");
                System.out.println("                |  |:  :  :  |  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(c==3)
            {
                System.out.println("                     __ __ __                             ");
                System.out.println("                    |  |  |  |                           ");
                System.out.println("                    |..|..|..|                             ");
                System.out.println("                    |  |  |  |                           ");
                System.out.println("                    |  |  |  |                           ");
                System.out.println("                  __|  |  |  |__                                 ");
                System.out.println("                 /..|  :  :  |  :                      ");
                System.out.println("                /  /:  :  :  |  :                       ");
                System.out.println("                |  |:  :  :  |  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(c==4)
            {
                System.out.println("                        __                              ");
                System.out.println("                     __|  |__                          ");
                System.out.println("                    |..|..|  |                           ");
                System.out.println("                    |  |  |..|__                         ");
                System.out.println("                    |  |  |  |..|                         ");
                System.out.println("                  __|  |  |  :  |                               ");
                System.out.println("                 /..|  :  :  :  :                      ");
                System.out.println("                /  /:  :  :  :  :                       ");
                System.out.println("                |  |:  :  :  :  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(c==5)
            {
                System.out.println("                        __                              ");
                System.out.println("                     __|  |__                          ");
                System.out.println("                    |..|..|  |                           ");
                System.out.println("                    |  |  |..|__                         ");
                System.out.println("                    |  |  |  |..|                         ");
                System.out.println("                 __ |  |  |  :  |                               ");
                System.out.println("                |..||  :  :  :  :                      ");
                System.out.println("                |  |:  :  :  :  :                       ");
                System.out.println("                |  |:  :  :  :  :                     ");
                System.out.println("                \\              /                   ");
                System.out.println("                 \\            /                      ");
                System.out.println("                  \\          /                       ");
            }
            else if(c==6)
            {
                System.out.println("      ---    ");
                System.out.println("     |    )  ");
                System.out.println("     |     ) ");
                System.out.println("     |    )  ");
                System.out.println("    /    /    ");
                System.out.println("   /    /    ");
                System.out.println("  /    /                  ");
                System.out.println(" /    /----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
                System.out.println("|                      ]  ");
                System.out.println("|      ----------------   ");
            }
            try 
            {
                Thread.sleep(4000);
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("\u000C");    
            if(u==c)
            {
                System.out.println("Hey, you are OUT !");
                break;
            }
            else
                cu+=u;

        }
        try 
        {
            Thread.sleep(4000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("\u000C");
        System.out.println("Your total score is "+cu);//displaying total of players
    }
}