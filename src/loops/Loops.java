/* Contributor 2020/10/06 loops

when ever we need to repeat code it is Not good to copy and paste the code
into your program and then run it again. we use the data structuremcallled loops
there are a number of types of loops that we canuse to repeat the code. It will
depend on what you are repeating and there are a number of conditions that need 
to be statisfied when decideing which lopp to use.(There are 3 loops that we will
consider 1.for loop
2. Do-while loop
3.while loop
each one of these loops is used in diffrent circumstances and you need to
decide before you write the code,which loop to use.
STEP 1 : is the loop going to repeat (verb iterrate) (noun iteration(repititions))
for a known number of times? If the answer is yes then you use a for loop, if
the answer is NO then you can use either a do-while loop or a while loop.
let us look at the for loop
Eg: calculate the vat (15%) on the 3 book prices.Quite clearly we can see that the
code needs to run for a known number of times,namely 3 times.
THere for we use a loop
EG 2: The hight restriction on customers wanting to go the ride at gold reef city
they have to be above 1.5M in hight.This is an example of a loop that will
iterate for an unknown number of times. so we will use either a do-while
loop or a while loop
THE FOR LOOP \
TEMPLATE
for (where to start;where to end;how to get from the start to the end)
{
all the code that must be iteratedd
}



 */
package loops;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Loops {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String priceStr = "";
        double price = 0.0;
        double vat = 0.0;
        double sell = 0.0;
        //for loop needs a variable as the counter for the iterations
        
        int count =0;
        for(count = 1; count <= 3; count = count + 1)
        {  
        priceStr = JOptionPane.showInputDialog("Please enter the book price");
        price = Double.parseDouble(priceStr);
        vat = 15* price /100;
        sell = price + vat;
        System.out.println("The selling price of the book is R" + sell);
        }
        
        
        
        
        
    }
    
}
