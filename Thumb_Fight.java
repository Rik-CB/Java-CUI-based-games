import java.util.*;
public class Thumb_Fight 
{
    public static void Tf()
    {
        Scanner sc = new Scanner(System.in);
        for(int i=1;i<=10;i++)
        {
            System.out.println("1.Finger up");
            System.out.println("2.Finger down");
            int p = sc.nextInt();
            if(p==1)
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
            if(p==2)
            {
                System.out.println("   -------------    ");
                System.out.println("  /             ]          ");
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
            int max = 2,min = 1 ;
            int range = max - min +1;
            int c = (int)((Math.random()*range)+min);//opponent in this case computer 
            System.out.println("Computer Gives");
            if(c==1)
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
            if(c==2)
            {
                System.out.println("   -------------    ");
                System.out.println("  /             ]          ");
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
            System.out.println("Well the winner is ...");
            if(p==1 && c==2)
            {
                System.out.println("Player  wins");
                System.out.println("     ----------------------                                     ");
                System.out.println("    /                      )                     ");
                System.out.println("   /    ------------------ ----------------\\    ");
                System.out.println("  /    /                  [                 \\   ");
                System.out.println(" /    /----------------  ----------------     |                      ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|      ----------------  ----------------     |                  ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|      ----------------  ----------------     |                  ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|      ----------------  ----------------     |                  ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|----------------------  ---------------------|           ");
            }
            else if(c==1 && p==2)
            {
                System.out.println("Computer  wins");
                System.out.println("                     ----------------------                                     ");
                System.out.println("                    (                     \\       ");
                System.out.println("   /-----------------  ---------------\\   \\    ");
                System.out.println("  /    /            ]                  \\   \\   ");
                System.out.println(" /    /----------------  ----------------     |                      ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|      ----------------  ----------------     |                  ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|      ----------------  ----------------     |                  ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|      ----------------  ----------------     |                  ");
                System.out.println("|                      ][                     |                        ");
                System.out.println("|----------------------  ---------------------|"); 
            }
            else
            {
                System.out.println("Tie");
            }
        }               
    }//end of void
}//end of class
//end of game yayyyyyyyyyyyyyyyyy