package ClassWorkPatternProblems;

public class HollowEquilateralTriangle {

    public static void main(String[] args) {
        
        for (int i = 1; i <= 5; i++) {
            
            // Print spaces
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            
            // Print stars and hollow spaces
            for (int k = 1; k <= i; k++) {
                if (k == 1 || i == 5 || k == i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");  // two spaces for proper alignment
                }
            }
            
            System.out.println();
        }
    }
}