import java.util.Scanner;

public class Test {
    public static void main(String [] args){
        System.out.println("Enter two strings");
        Scanner sc=new Scanner(System.in);
        //input strings 
        String a=sc.nextLine();
        String b=sc.nextLine();
        dp [][] c=new dp[a.length()+1][b.length()+1];
        //allocate memory for LCS
        for(int i=0;i<=a.length();i++){
            for(int j=0;j<=b.length();j++){
                c[i][j]=new dp();
            }
        }
        // for LRS
        dp [][] c1=new dp[a.length()+1][b.length()+1];
        for(int i=0;i<=a.length();i++){
            for(int j=0;j<=b.length();j++){
                c1[i][j]=new dp();
            }
        }
        LCS.findLCS(a, b, c);// fill table
        System.out.print("LCS: ");
        LCS.printLCS(a,c,a.length(),b.length());// print LCS
        System.out.println("\nCost: "+c[a.length()][b.length()].val);// print cost
        LRS.findLRS(a,c1);// fill table
        System.out.print("LRS: ");
        LRS.printLRS(a,c1,a.length(),a.length());//print LRS 
        System.out.println("\nCost: "+c1[a.length()][a.length()].val);// print cost
        sc.close();
    }
}
