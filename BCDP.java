import java.util.*;
import java.io.*;

public class BCDP
{
    public static void feedback()throws IOException
    {
        FileWriter fw = new FileWriter("Feedback.txt",true);
        BufferedWriter br = new BufferedWriter(fw);
        PrintWriter pw = new PrintWriter(br);
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your NAME :");
        String nm = sc.nextLine();
        System.out.println(" and your FEEDBACK on this game : ");
        String f = sc.nextLine();
        
        pw.println(nm+" has a feedback "+" '"+f+"' ");
    }
    public static void credits()
    {
        System.out.println("\u000c");
        System.out.println("For making this game succesful I have taken the help of");
        System.out.println("Blackbox.ai , it is a wonderful tool . You can use it ");
        System.out.println("and everything else from my Class 10 and Class 9 Computer");
        System.out.println("Applications Knowledge !");
        try
        {
            Thread.sleep(6000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("\u000c");
        System.out.println("Sorry , in this game there is no score calculation");
        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("neither saving score . It is an PRE ALPHA VERSION OF Game");
        try
        {
            Thread.sleep(4000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("BCDP - 'Babu','Chor','Dakat','Police'.");
        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("I hope you had fun playing this game !");
        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
    public static void mainGame()
    {
        Scanner sc = new Scanner(System.in);                
        String[] P = new String[4];                             //
        String[] B = {"Babu", "Chor", "Dakat", "Police"};       //
        int babu=500;                                           //            
        int chor=150;                                           //                           
        int dakat=150;                                          //       Initialisation                                                                                                                                                                                                                     //It is Rishit's Program !  
        int police=300;                                         //                                                    
        int sum=0;                                              //   
        String command = "";                                    //                                      
        String find = "";                                       //                                                      
        System.out.println("\u000c");
        System.out.println("Enter the name of FOUR PLAYERS: ");//input
        for (int i = 0; i < 4; i++)
        {
            P[i] = sc.next();
        }

        System.out.println("Enter the number of rounds to play: ");
        int rounds = sc.nextInt();

        System.out.println("\n");

        for (int j = 1; j <= rounds; j++)
        {
            System.out.println("Round no." + j);

            Collections.shuffle(Arrays.asList(B));//shuffling

            for (int i = 0; i < 4; i++)
            { 
                if(B[i].equals("Babu")==true )
                    System.out.println(P[i] + " - " + B[i]);
                if(B[i].equals("Police")==true)
                    System.out.println(P[i] + " - " + B[i]);
            }
            System.out.println("");
            System.out.println("Babu , give command that whom will police catch ?");
            command = sc.next();
            System.out.println("Police enter who is "+command+" ?");
            find = sc.next();
            System.out.println("");
            for(int i=0;i<4;i++)
            {
                if(P[i].equalsIgnoreCase(find)==true)
                {
                    if(B[i].equalsIgnoreCase(command)==true)
                    {
                        System.out.println("Yes , Police you are right?");
                        System.out.println(find+" is "+command);
                        System.out.println("");
                    }
                }
                else
                {
                    if(B[i].equalsIgnoreCase(command)==true)
                    {
                        System.out.println("No,you are wrong !");
                        System.out.println(P[i]+" is "+command);
                        System.out.println("");
                    }
                }
            }
            
            System.out.println("");
        }
        try
        {
            Thread.sleep(5000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("\u000c");
        
        System.out.println("Do you want to restart");
        String h=sc.next();
        if(h.equalsIgnoreCase("yes")==true)
            main();
        else
            System.exit(0);
    }
    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("                                         Welcome to BCDP");
        System.out.println("What do you want to do ?");
        System.out.println("1.) Play Game");
        System.out.println("2.) Read Credits");
        System.out.println("3.) Give Feedback about the game");
        System.out.println("Enter the desired number to run the program !");
        int choice =sc.nextInt();
        if(choice==1)
            mainGame();
        else if(choice ==2)    
            credits();
        else if(choice ==3)
        {
            try
            {
                feedback();
            }
            catch(IOException ioe)
            {
                
            }
        }
    }//end of main
}//end of class
















































//This game has been made by Rishit Mondal
//If you want to contact me in mail
//Gmail - mondalrishit8@gmail.com
// My whatsapp No. and Phone No. : 7003872717