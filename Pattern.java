public class Pattern {
    public static void main(String[] args) {
        int a=5;
        //int number=1;
        //int b=4;
        /* Hallow rectangle  
        for(int i=1;i<=a;i++){
            for(int j=1;j<=b;j++){
                if(i==1 || j==1 || i==a || j==b){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
            }
            System.out.println();
         }*/

            //inverted pyramid
         /*for (int i=a;i>=1;i--){
            for (int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
         }*/

         //half pyramid numbers
        /* for(int i=a;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
           System.out.println();
         }*/

         //floyds triangle
        /*for(int i=1;i<=a;i++){
            for(int j=1;j<=i;j++){
                System.out.print(number+" ");
                number++;
                
            }
            System.out.println();
            
        } */
       //0-1 triangle 
        for(int i=1;i<=a;i++){
            for(int j=1;j<=i;j++){
                int sum=i+j;
                if(sum%2==0){
                    System.out.print(1);
                }else{
                    System.out.print(0);
                }
            }
            System.out.println();
        }

    }
    
}
