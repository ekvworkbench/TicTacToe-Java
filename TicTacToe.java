//This code was NOT written by AI

import java.util.Scanner;
class TicTacToe
{
    String[][] grd=new String[3][3];
    static String x="x";
    static String o="o";
    static String[] players=new String[250];
    static int[] wins=new int[250];
    static int[] losses=new int[250];
    static int[] ties=new int[250];
    static int num=0;
    public static void main(String args[])
    {
        System.out.println("Welcome to TicTacToe!\n");
        m();
        Scanner s=new Scanner (System.in);
        System.out.println("\n\nOverall Stats:\n");
        displayStats();
        String choice;
        System.out.println("\n\nWould you like to play again?");
        choice=s.nextLine().trim();
        while(choice.equalsIgnoreCase("yes")  || choice.equals("1"))
        {
            System.out.println("\n");
            m();
            System.out.println("\n\nOverall Stats:\n");
            displayStats();
            System.out.println("\n\nWould you like to play again?");
            choice=s.nextLine().trim();
        }
    }
    public static void m()
    {
        TicTacToe ob=new TicTacToe();
        Scanner s=new Scanner (System.in);
        System.out.print("Enter name of player x: ");
        String x1=s.nextLine();
        x1=x1.trim();
        while (x1.length()==0)
        {
            System.out.println("ERROR: Name cannot be blank!");
            System.out.print("Enter name of player x: ");
            x1=s.nextLine();
            x1=x1.trim();
        }
        System.out.println("\n");
        System.out.print("Enter name of player o: ");
        String y1=s.nextLine();
        y1=y1.trim();
        while (x1.equalsIgnoreCase(y1) || y1.length()==0)
        {
            System.out.println("ERROR: A different name for player o is needed! / Name cannot be blank!");
            System.out.print("Enter name of player o: ");
            y1=s.nextLine();
            y1=y1.trim();
        }
        int c;
        ob.reset();
        System.out.print("\n");
        ob.print();
        System.out.println("\n");
        System.out.println("To enter 'x' or 'o', type in the co-ordinates of the cell.");
        System.out.print("Example: for (1,2), just enter 12");
        System.out.println("\n");
        System.out.print("Enter the name of the first player: ");
        String k=s.nextLine().trim();
        String gm;
        int k2;
        while (!k.equalsIgnoreCase(x1) && !k.equalsIgnoreCase(y1))
        {
            System.out.println("ERROR: Invalid player name!");
            System.out.print("Enter the name of the first player: ");
            k=s.nextLine().trim();
        }
        if(k.equalsIgnoreCase(x1))
        {
            k2=0;
        }
        else
        {
            k2=1;
        }
        for(int i=k2; i<=10; i++)
        {
            System.out.print("\n");
            ob.print();
            System.out.println("\n");
            gm=ob.gameover();
            if(gm.equals("d"))
            {
                ob.nPrint("IT'S A TIE!",25);
                ob.updateStats(x1,y1,0);//0 for tie
                break;
            }
            else if(gm.equals("x"))
            {
                ob.nPrint(x1+" WINS!",25);
                ob.updateStats(x1,y1,1);
                break;
            }
            else if(gm.equals("o"))
            {
                ob.nPrint(y1+" WINS!",25);
                ob.updateStats(x1,y1,2);
                break;
            }
            if(i%2==0)
            {
                System.out.println("Player: "+x1);
                System.out.print("Enter co-ordinates: ");
                String co=s.nextLine().trim();
                while(!ob.isDigits(co) || co.length()!=2)
                {
                    System.out.println("ERROR: 2 digit integer input required!");
                    System.out.print("Enter co-ordinates: ");
                    co=s.nextLine().trim();
                }
                c=Integer.parseInt(co);
                if(ob.fill(x,c)==false)
                {
                    System.out.println("ERROR: Invalid co-ordinates");
                    i--;
                }
            }
            else
            {
                System.out.println("Player: "+y1);
                System.out.print("Enter co-ordinates: ");
                String co=s.nextLine().trim();
                while(!ob.isDigits(co) || co.length()!=2)
                {
                    System.out.println("ERROR: 2 digit integer input required!");
                    System.out.print("Enter co-ordinates: ");
                    co=s.nextLine().trim();
                }
                c=Integer.parseInt(co);
                if(ob.fill(o,c)==false)
                {
                    System.out.println("ERROR: Invalid co-ordinates");
                    i--;
                }
            }
        }
    }
    boolean fill(String a, int b)
    {
        int j=b%10;
        int i=b/10;
        if (i<0 || i>2 || j<0 || j>2)
        {
            return false;
        }
        if(!grd[i][j].equals("x") && !grd[i][j].equals("o"))
        {
            grd[i][j]=a;
            return true;
        }
        else
        {
            return false;
        }
    }
    void reset()
    {
        int j, i;
        for(i=0; i<3; i++)
        {
            for(j=0; j<3; j++)
            {
                grd[i][j]="("+i+","+j+")";
            }
        }
    }
    void print()
    {
        int j, i;
        for(i=0; i<3; i++)
        {
            for(j=0; j<3; j++)
            {
                System.out.print(grd[i][j]+"\t");
            }
            System.out.println();
        }
    }
    String gameover()
    {
        String g="d";
        g=win();
        if(!g.equals("d"))
        {
            return g;
        }
        int j, i;
        for(i=0; i<3; i++)
        {
            for(j=0; j<3; j++)
            {
                if(!grd[i][j].equals("o") && !grd[i][j].equals("x"))
                {
                    g="n";
                    break;
                }
            }
            if(g.equals("n"))
            {
                break;
            }
        }
        return g;
    }
    String win()
    {
        String w="d";
        int j, i;
        for(i=0; i<3; i++)
        {
            if(grd[i][0].equals(grd[i][1]) && grd[i][1].equals(grd[i][2]))
            {
                w=grd[i][0];
                break;
            }
        }
        if(w.equals("d"))
        {
            for(j=0; j<3; j++)
            {
                if(grd[0][j].equals(grd[1][j]) && grd[1][j].equals(grd[2][j]))
                {
                    w=grd[0][j];
                    break;
                }
            }
        }
        if(w.equals("d"))
        {
            if(grd[0][0].equals(grd[1][1]) && grd[1][1].equals(grd[2][2]))
            {
                w=grd[0][0];
            }
        }
        if(w.equals("d"))
        {
            if(grd[2][0].equals(grd[1][1]) && grd[1][1].equals(grd[0][2]))
            {
                w=grd[2][0];
            }
        }
        return w;
    }
    void updateStats(String p1,String p2, int winner)
    {
        int i = playerIndex(p1);
        int j = playerIndex(p2);
        if(winner==1)
        {
            wins[i]=wins[i]+1;
            losses[j]=losses[j]+1;
        }
        else if (winner==2)
        {
            wins[j]=wins[j]+1;
            losses[i]=losses[i]+1;
        }
        else
        {
            ties[i]=ties[i]+1;
            ties[j]=ties[j]+1;
        }
    }
    int playerIndex(String p)
    {
        int i;
        for(i=0; i<num; i++)
        {
            if (players[i].equalsIgnoreCase(p))
            {
                return i;
            }
        }
        num=num+1;
        if (num>250)
        {
            System.out.print("Oops! We ran into a problem. ");
            System.out.println("(ERROR: Player limit exceeded!)");
            System.out.println("Increase the limit and try again.");
            System.exit(0);
        }
        players[i]=p.toLowerCase();
        return i;
    }
    static void displayStats()
    {
        System.out.println("NAME OF PLAYER:\t\t[WINS ; LOSSES ; TIES]\n");
        for(int i=0; i<num; i++)
        {
            System.out.println(players[i]+":                ["+wins[i]+" ; "+losses[i]+" ; "+ties[i]+"]");
        }
    }
    void nPrint(String s, int n)
    {
        for(int i=1; i<=n; i++)
        {
            System.out.println(s);
        }
    }
    boolean isDigits(String st)
    {
        if (st.length()==0)
        {
            return false;
        }
        boolean D=true;
        for (int i=0; i<st.length(); i++)
        {
            if(!Character.isDigit(st.charAt(i)))
            {
                D=false;
                break;
            }
        }
        return D;
    }
}
