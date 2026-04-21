package Animation;
/**
 * This class gives an animated tutorial for playing the game
 */
public class TTT_Tutorial
{
  public void tutorial()
  {
      System.out.println("  1 2 3                            ");
      System.out.println("  4 5 6                            ");
      System.out.println("  7 8 9                            ");
      try
        {
            Thread.sleep(5000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
      System.out.println("These numbers represents the position of X and 0 just like in real life : ");
      try
        {
            Thread.sleep(8000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
      System.out.println("     |   |                           ");
      System.out.println("   ==========                           ");
      System.out.println("     |   |                            ");
      System.out.println("   ==========                         ");
      System.out.println("     |   |                      ");
      try
        {
            Thread.sleep(4000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
      System.out.println("\u000c");
      System.out.println("Player 1's input is been indicated by X and");
      System.out.println("Player 2's input is being indicated by 0 ...");
      try
        {
            Thread.sleep(11000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
      System.out.println("\u000c");
      System.out.println("This is still in work in progress condition , if there are any bug then feel free to give us review");
      System.out.println("on the review section and state the glitch happening");
      try
        {
            Thread.sleep(20000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
      System.out.println("\u000c");
      System.out.println("Thank you");
      try
        {
            Thread.sleep(2000);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
      System.out.println("\u000c");  
      System.exit(0);
  }
}