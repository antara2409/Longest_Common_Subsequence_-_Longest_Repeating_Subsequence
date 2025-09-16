public class LRS {
    static void findLRS(String a,dp c[][]){ // similar to LCS
        for(int i=1;i<=a.length();i++){
            for(int j=1;j<=a.length();j++){
                if (a.charAt(i - 1) == a.charAt(j - 1) && i != j) { //here is the difference that i != j as it is same string 
                    c[i][j].val = c[i - 1][j - 1].val + 1;
                    c[i][j].dir = 'd';// move in diagonal 
                } else {
                    if (c[i - 1][j].val >= c[i][j - 1].val) { //again compare and move up or side
                        c[i][j].val = c[i - 1][j].val;
                        c[i][j].dir = 'u';
                    } else {
                        c[i][j].val = c[i][j - 1].val;
                        c[i][j].dir = 's';
                    }
                }

            }
        }
    }
    static void printLRS(String a, dp[][] c, int i, int j) { // same as LCS
        if (i == 0 || j == 0) return;
        if (c[i][j].dir == 'd') {
            printLRS(a, c, i - 1, j - 1);
            System.out.print(a.charAt(i - 1));
        } else if (c[i][j].dir == 'u') {
            printLRS(a, c, i - 1, j);
        } else {
            printLRS(a, c, i, j - 1);
        }
    }
}