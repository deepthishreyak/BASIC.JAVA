public class hello {
    public static void main(String args[]){
/*adding  */
    System.out.println(3 + 5);
    System.out.println(2 + 4);

    /* adding two numbers*/
    int num1 = 3;
    int num2 = 5;
    int result = num1 + num2;
    System.out.println(result);

    /*Data types primitive DT*/
    int i = 10;
    double d = 10.5;
    char c = 'A';
    boolean b = true; 

    /*type conversion*/
    int a = 25;
    byte k = (byte) a;
    System.out.println(k);

    float f = 12.7f;
    int t = (int)f;
    System.out.println(t); 

    /*if else if*/
    int x = 10;
    int y = 23;
    int z = 4;
    if (x > y && x > z)
      System.out.println(x);

    else if (y > x && y > z)
        System.out.println(y);

    else
        System.out.println(z); 

      /*switch case*/
      int n = 2;

      switch(n){
        case 1:
          System.out.println("Monday");
          break;
        case 2:
          System.out.println("Tuesday");
          break;
        case 3:
          System.out.println("Wednesday");
          break;
        case 4:
          System.out.println("Thursday");
          break;
        case 5:
          System.out.println("Friday");
          break;
        case 6:
          System.out.println("Saturday");
          break;
        case 7:
          System.out.println("Sunday");
          break;
        default:
          System.out.println("Invalid day");
      }

     /* while*/
     int i = 1; i = 3;
     while (i <= 4){
     System.out.println("Hi" + i);
      i++;
     }
     System.out.println("Bye" + i); 

     /*Do while loop*/

     int i = 5;
     do {
      System.out.println("hui" + i);

      i++;
     }while (i<=8); 

     /*for loop */
     for (int i=1;i<=5;i++){
      System.out.println("Day" + i);
      }
    }
}
