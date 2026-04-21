import java.util.*;
import java.io.*;

public class UNO
{
    public static void feedback()throws IOException
    {
        FileWriter fw = new FileWriter("FeedbackUNO.txt",true);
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
        System.out.println("");
        String R[] ={"*0","*1","*2","*3","*4","*5","*6","*7","*8","*9","*+2","*"};
        String B[] ={"'0","'1","'2","'3","'4","'5","'6","'7","'8","'9","'+2","'"};
        String G[] ={"^0","^1","^2","^3","^4","^5","^6","^7","^8","^9","^+2","^"};
        String Y[] ={"/0","/1","/2","/3","/4","/5","/6","/7","/8","/9","/+2","/"};
        String W[] ={"B","+4","R"};

        String P[] = new String [20];//player
        String C[] = new String [20];//computer

        System.out.println("Enter player name : ");
        String p_name = sc.next();

        int max = 11,min = 1 ;      // For types of card
        int range = max - min +1;   // ,,   ,,    ,,  ,, 

        int mx = 5,mn = 1;   // For the colour of card
        int r = mx - mn + 1; // ,,   ,,  ,,    ,,   ,,

        int ma = 3,mi = 1;    // For the wild card
        int ra = ma - mi + 1; // ,,   ,,  ,,    ,,  

        for(int i=0;i<8;i++)
        {
            int ct = (int)((Math.random()*range)+min);//type of card
            int cc = (int)((Math.random()*r)+mn);     //colour of card
            int cw = (int)((Math.random()*ra)+mi);    //wild card
            if(cc == 1)
                P[i] = R[ct];
            if(cc == 2)
                P[i] = B[ct];
            if(cc == 3)
                P[i] = G[ct];
            if(cc == 4)
                P[i] = Y[ct];
            if(cc == 5)
                P[i] = W[cw];
        }

        System.out.println(p_name+" your cards are : ");
        for(int i=0;i<7;i++)
        {   if(P)
            System.out.println(P[i]);
        }
    }
    public static void How()
    {
        System.out.println("This game is an potrayal of the famous Card playing game called 'UNO'");
        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("\u000c");
        System.out.println("Here you have to compete with computer");
        try
        {
            Thread.sleep(2000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("and the four colours have been defined by symbols ");
        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("This is what the symbols mean :- ");
        try
        {
            Thread.sleep(3000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        System.out.println("BLUE   -- ' ");
        System.out.println("GREEN  -- * ");
        System.out.println("YELLOW -- ^ ");
        System.out.println("RED    -- ` ");
    }

    public static void main()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("                                         Welcome to UNO");
        System.out.println("What do you want to do ?");
        System.out.println("1.) Play Game");
        System.out.println("2.) Read Credits");
        System.out.println("3.) Give Feedback about the game");
        System.out.println("4.) How to play the game");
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
        else if(choice == 4)
        {
            How();
        }
    }//end of main
}//end of class






//This game has been made by Rishit Mondal
//If you want to contact me in mail
//Gmail - mondalrishit8@gmail.com
// My whatsapp No. and Phone No. : 7003872717