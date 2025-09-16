public class LCS {
    static void findLCS(String a,String b,dp c[][]){
        for(int i=0;i<=a.length();i++) {
            for(int j=0;j<=b.length();j++){
                if(i==0 || j==0){
                    c[i][j].val=0;
                    c[i][j].dir='h';
                }
                else{
                    if(a.charAt(i-1) != b.charAt(j-1)){ // if caharcters are uneual check for maximum of up and side 
                        c[i][j].val=Math.max(c[i-1][j].val,c[i][j-1].val);
                        if(c[i-1][j].val >= c[i][j-1].val){
                            c[i][j].dir='u';
                        }
                        else{
                            c[i][j].dir='s';
                        }
                    }
                    else{// else if it is match then add 1 to diagonal value
                        c[i][j].val=c[i-1][j-1].val+1;
                        c[i][j].dir='d';
                    }
                }
            }
        }
    }
    static void printLCS(String a,dp c[][],int i,int j){//backtracking LCS
        if(i==0 || j==0) return;// last element of LCS in reverse
        if(c[i][j].dir=='d'){
            printLCS(a, c, i-1, j-1); // diagonal element called
            System.out.print(a.charAt(i-1));//This is return after recurssion because we are traversing in reverse direction
        }
        else{
            if(c[i][j].dir=='u'){// u means move up or else s for side
                printLCS(a,c,i-1,j);
            }
            else{
                printLCS(a, c, i, j-1);
            }
        }
    }
}