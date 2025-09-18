import java.util.Scanner;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

// Cs lab øvelser
        // 1.
                System.out.println ();
                System.out.println (" \tName\t\tHometown\t\tSchool") ;
                System.out.println ("\t====\t\t========\t\t========");
                System.out.println ("\tNicklas\t\tNah\t\t\t\tSchool1");
                System.out.println ("\tNahson\t\tNahtown\t\t\tNahtown1");
                System.out.println ("\t====\t\t========\t\t========");
                System.out.println ("\tNicklas\t\tNah\t\t\t\tSchool2");
                System.out.println ("\tNahson\t\tNahtown\t\t\tNahtown2");
                System.out.println ();


// 2. Hmmm "interesting" assignment
        System.out.println ();
        System.out.println("///////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\");
        System.out.println("==\t\t\tStudent Points\t\t\t==");
        System.out.println("\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\///////////////////");
        System.out.println ();
        System.out.println("Name\t\t\tLab\t\t\tBonus\t\t\tTotal");
        System.out.println("----\t\t\t---\t\t\t-----\t\t\t-----");


        String name1 = "Guttenburg";
        int lab1 = 45;
        int bonus1 = 5;
        int total1 = lab1 + bonus1;
        System.out.println(name1 + "\t\t" + lab1 + "\t\t\t" + bonus1 + "\t\t\t\t" + total1);

        String name2 = "Ole";
        int lab2 = 38;
        int bonus2 = 7;
        int total2 = lab2 + bonus2;
        System.out.println(name2 + "\t\t\t\t" + lab2 + "\t\t\t" + bonus2 + "\t\t\t\t" + total2);

        String name3 = "Bjarne";
        int lab3 = 50;
        int bonus3 = 10;
        int total3 = lab3 + bonus3;
        System.out.println(name3 + "\t\t\t" + lab3 + "\t\t\t" + bonus3 + "\t\t\t\t" + total3);

        String name4 = "Mads";
        int lab4 = 42;
        int bonus4 = 6;
        int total4 = lab4 + bonus4;
        System.out.println(name4 + "\t\t\t" + lab4 + "\t\t\t" + bonus4 + "\t\t\t\t" + total4);

        String name5 = "Bølle";
        int lab5 = 47;
        int bonus5 = 8;
        int total5 = lab5 + bonus5;
        System.out.println(name5 + "\t\t\t" + lab5 + "\t\t\t" + bonus5 + "\t\t\t\t" + total5);
        System.out.println ();



// 3.1
        System.out.println ("This is a long string that is the " +
                "concatenation of two shorter strings.");
        System.out.println ("The first computer was invented about " + 55 +
                "years ago."); // They forgot a space after "about" in this string segment fixed here.
        System.out.println ("8 plus 5 is " + 8 + 5); // Here the + adds the 2 "values" as if it is text
        System.out.println ("8 plus 5 is " + (8 + 5)) ; // Here it does the math ()
        System.out.println (8 + 5 + " equals 8 plus 5."); // Here it treats the values as math because it comes first. What comes first is important.
        System.out.println ();



// 3.2
int robins = 10;
int canaries = 13; // Made int since this is better for scale. Let's say we get another robin someday :D
int birds;
System.out.println("Ten robins plus " + canaries + " canaries is " + (robins + canaries) + " birds."); // But still the "Ten" has to be rewritten.
        System.out.println ();



        // 4.1

        // variable is variable can be changed, constant is constant and cant be changed. ex. int x = 3; (variable) final double x = 3; is a constant.

        // 4.2
        // int x; loads x into memory
        // int x = 3; does the same but add the value 3 to x
        // x = 3; changes value of x to 3. This can only happen if x is in memory

        // 4.3

       // int val1, val2, val3;
        //double average;
        //Scanner scan = new Scanner(System.in) ;

// get three values from user
       // System.out.println("Please enter three integers and " +
         //       "I will compute their average");
       // val1 = scan.nextInt();
       // val2 = scan.nextInt();
      //  val3 = scan.nextInt();
//compute the average
//average = (val1 + val2 + val3) / 3.0;
//print the average
//System.out.println("This is the average " + average);
      //  System.out.println ();





// 4.4
        int a = 3 ,b = 10, c = 7;
        double w = 12.9, y = 3.2;

        // a.
        System.out.println(a + b * c);
        // b.
        System.out.println(a - b - c);
        // c.
        System.out.println(a / b);
        // d.
        System.out.println(b / a);
        // e.
        System.out.println(a - b / c);
        // f.
        System.out.println(w / y);
        // g.
        System.out.println(y / w);
        // h.
        System.out.println(a + w / b);
        // i.
        System.out.println(a % b / y);
        // j.
        System.out.println(b % a);
        // k.
        System.out.println(w % y );
        System.out.println ();




 //4.5

    }
}
