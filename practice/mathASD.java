public class mathASD {
    public static void main(String[] args) {

int x = 4;
int y = 5;

//for min or max no.
Math.max(x,y);
Math.min(x,y);
System.out.println("maximum number is " + Math.max(x,y));
System.out.println("minimum number is " + Math.min(x,y));

Math.sqrt(x);
System.out.println("squre root of X is " + Math.sqrt(x));

Math.pow(x,y);
System.out.println("the value of X to the power Y is " + Math.pow(x,y));

Math.round(3.6);
Math.ceil(8.1);
Math.floor(4.6);
System.out.println(Math.round(3.6));
System.out.println(Math.ceil(8.1));
System.out.println(Math.floor(4.6));

Math.random();//randmon no. b\w 0 to 1
System.out.println(Math.random());

int randomNum = (int)(Math.random()*101);// random no. b\w 0 to 100 
System.out.println(randomNum);

    }
}
