/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package markyyyy;

import java.util.Scanner;

import static java.lang.Math.*;/**
 *
 * @author Kyle Cardeño
 */
public class Markyyyy {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner one = new Scanner(System.in);
         
          // PROBLEMA GINHAWAG LALOM 1: TRIGONOMETRIC FUNCTION CALCULATOR
      
         System.out.println("Problem 1: Trigonometric Function Calculator");

         System.out.print("Enter angle in degrees: ");
        double angle = one.nextDouble();

         System.out.println("1. Sine");
         System.out.println("2. Cosine");
         System.out.println("3. Tangent");
         System.out.println("4. All three");
         System.out.print("Enter your choice: ");

        int choice = one.nextInt();

        double radians = Math.toRadians(angle);

        double normalized = angle % 360;

        if (normalized < 0)
            normalized = normalized + 360;

        boolean tangentWarning =
                Math.abs(normalized - 90) <= 1 ||
                Math.abs(normalized - 270) <= 1;

        if (choice == 1) {

             System.out.println("Sine: " + Math.sin(radians));

        } else if (choice == 2) {

             System.out.println("Cosine: " + Math.cos(radians));

        } else if (choice == 3) {

            if (tangentWarning)
                System.out.println("Warning: Tangent is undefined near 90 or 270 degrees.");
            else
                System.out.println("Tangent: " + Math.tan(radians));

        } else if (choice == 4) {

         System.out.println("Sine: " + Math.sin(radians));
         System.out.println("Cosine: " + Math.cos(radians));

            if (tangentWarning)
                System.out.println("Warning: Tangent is undefined near 90 or 270 degrees.");
            else
                System.out.println("Tangent: " + Math.tan(radians));

        } else {

            System.out.println("Invalid choice.");

        }

        /*
         * Critical Thinking:
         
        1.Because Java's Math trigonometric functions utilize radians, we convert degrees to radians.
         
        2. When cosine is zero, as it is at 90 and 270 degrees, the tangent is undefined.   
          
        3.To add reciprocal functions, use:
        Cot = 1/tan, sec = 1/cos, and csc = 1/sin.


         */

       // PROBLEMA EXHALES DEEPLY 2: ANGLE QUADRANT DETECTOR

         System.out.println();
         System.out.println("Problem 2: Angle Quadrant Detector");
         System.out.print("Enter angle in degrees: ");
             double angle2 = one.nextDouble();

           if (angle2 == 0) {

         System.out.println("The angle is on the x-axis.");
         System.out.println("Sine: 0");
         System.out.println("Cosine: Positive");
         System.out.println("Tangent: 0");

       } else if (angle2 == 90) {

         System.out.println("The angle is on the y-axis.");
         System.out.println("Sine: Positive");
         System.out.println("Cosine: 0");
         System.out.println("Tangent: Undefined");

       } else if (angle2 == 180) {

         System.out.println("The angle is on the x-axis.");
         System.out.println("Sine: 0");
         System.out.println("Cosine: Negative");
         System.out.println("Tangent: 0");

      } else if (angle2 == 270) {

         System.out.println("The angle is on the y-axis.");
         System.out.println("Sine: Negative");
         System.out.println("Cosine: 0");
         System.out.println("Tangent: Undefined");

      } else if (angle2 > 0 && angle2 < 90) {

         System.out.println("Quadrant I");
         System.out.println("Sine: Positive");
         System.out.println("Cosine: Positive");
         System.out.println("Tangent: Positive");

      } else if (angle2 > 90 && angle2 < 180) {

         System.out.println("Quadrant II");
         System.out.println("Sine: Positive");
         System.out.println("Cosine: Negative");
         System.out.println("Tangent: Negative");

      } else if (angle2 > 180 && angle2 < 270) {

         System.out.println("Quadrant III");
         System.out.println("Sine: Negative");
         System.out.println("Cosine: Negative");
         System.out.println("Tangent: Positive");

      } else if (angle2 > 270 && angle2 < 360) {

         System.out.println("Quadrant IV");
         System.out.println("Sine: Negative");
         System.out.println("Cosine: Positive");
         System.out.println("Tangent: Negative");

      } else {
          
           /*
         * Critical Thinking:
         *
         * 1. Normalizing the angle helps identify which
         *    quadrant the angle belongs to.
         *
         * 2. The sine,cosine,and tangent change depending
         *    on the quadrant.
         *
         * 3. Angles on the x-andy-axis require special attention
         *    because some trigonometric values can be zero or undefined.
          If the angle does not fall within the valid range, the program displays
          "Invalid angle.
         */

         System.out.println("Invalid angle.");
          // PROBLEMA NOO KO 3: RIGHT TRIANGLE SOLVER

          System.out.println();
          System.out.println("Problem 3: Right Triangle Solver");

          System.out.println("1. Two sides");
          System.out.println("2. One side and one angle");
          System.out.print("Enter your choice: ");

      int triangleChoice = one.nextInt();

                double a;
                double b;
                double c;
                double angleA;
                double angleB;

      if (triangleChoice == 1) {

         System.out.print("Enter side a: ");
             a = one.nextDouble();

         System.out.print("Enter side b: ");
             b = one.nextDouble();
             
           if (a <= 0) {
               System.out.println("Invalid side a. It must be positive.");

         } else if (b <= 0) {
               System.out.println("Invalid side b. It must be positive.");

           } else {

        // Pythagorean theorem
        c = Math.sqrt((a * a) + (b * b));

        // Find the angles
        angleA = Math.toDegrees(Math.atan(a / b));
        angleB = 90 - angleA;

        // Find the area
        double area = 0.5 * a * b;

        System.out.println();
        System.out.println("----- RESULTS -----");

        System.out.println("Side a: " + a);
        System.out.println("Side b: " + b);
        System.out.println("Side c: " + c);

        System.out.println("Angle A: " + angleA + " degrees");
        System.out.println("Angle B: " + angleB + " degrees");
        System.out.println("Angle C: 90 degrees");

        System.out.println("Area: " + area);
     }

           } else if (triangleChoice == 2) {

        System.out.print("Enter side a: ");
         a = one.nextDouble();

        System.out.print("Enter angle A: ");
          angleA = one.nextDouble();

          // Check side first
            if (a <= 0) {

        System.out.println("Invalid side. It must be positive.");

           } else if (angleA <= 0) {

        System.out.println("Invalid angle. It must be greater than 0.");

           } else if (angleA >= 90) {

        System.out.println("Invalid angle. It must be less than 90 degrees.");

           } else {

        // Find hypotenuse using sine
        c = a / Math.sin(Math.toRadians(angleA));

        // Find side b using tangent
        b = a / Math.tan(Math.toRadians(angleA));

        // Find the other angle
        angleB = 90 - angleA;

        // Find the area
        double area = 0.5 * a * b;

        System.out.println();
        System.out.println("----- RESULTS -----");

        System.out.println("Side a: " + a);
        System.out.println("Side b: " + b);
        System.out.println("Side c: " + c);

        System.out.println("Angle A: " + angleA + " degrees");
        System.out.println("Angle B: " + angleB + " degrees");
        System.out.println("Angle C: 90 degrees");

        System.out.println("Area: " + area);
    }

           } else {

        System.out.println("Invalid choice.");

     }

        /*
         * Critical Thinking:
         *
         * 1. Since one angle is already 90 degrees
         *   the other two angles must be less than 90 degrees.
         *
         * 2. The program uses the appropriate formula depending
         *    on the given values.
         *
         * 3. The program checks if the entered values are valid
         *    before calculating the triangle.
         */
        
        // PROBLEMANG WAY KAHUMANAN 4: TRIGONOMETRIC IDENTITY VERIFIER

        System.out.println();
        System.out.println("Problem 4: Trigonometric Identity Verifier");

        System.out.print("Enter angle in degrees: ");
        double angle4 = one.nextDouble();

        double theta = Math.toRadians(angle4);

        // Identity 1
        double left1 =
                Math.pow(Math.sin(theta), 2) +
                Math.pow(Math.cos(theta), 2);

        System.out.println();
        System.out.println("Identity 1: sin²θ + cos²θ = 1");

        if (left1 == 1.0)
            System.out.println("Result: Holds true.");
        else {
            System.out.println("Result: Does NOT hold.");
            System.out.println("Left side value: " + left1);
        }

        // Identity 2
        System.out.println();
        System.out.println("Identity 2: 1 + tan²θ = sec²θ");

        if (angle4 == 90 || angle4 == 270 || angle4 == -90 || angle4 == -270) {

            System.out.println("Skipped because tangent and secant are undefined.");

        } else {

            double left2 = 1 + Math.pow(Math.tan(theta), 2);

            double right2 = Math.pow(1 / Math.cos(theta), 2);

            if (left2 == right2)
                System.out.println("Result: Holds true.");
            else {
                System.out.println("Result: Does NOT hold.");
                System.out.println("Left side: " + left2 + " Right side: " + right2);
            }
        }


        // Identity 3
        double left3 = Math.sin(2 * theta);

        double right3 =
                2 * Math.sin(theta) * Math.cos(theta);

        System.out.println();
        System.out.println("Identity 3: sin(2θ) = 2sinθcosθ");

        if (left3 == right3)
            System.out.println("Result: Holds true.");
        else {
            System.out.println("Result: Does NOT hold.");
            System.out.println("Left side: " + left3 + " Right side: " + right3);
        }

        /*
         * Critical Thinking:
         *
         * 1. /*
         * Process Explanation / Critical Thinking:
         *
         * 1. Input & Conversion: The angle is entered in degrees and then 
         *    and converted to radians because Java's trigonometric functions
         *    (sin, cos, tan) require radians to work properly.
         *
         * 2. Calculating Both Sides: Each identity is solved by finding the 
         *    left side and right sides separately using standard Math 
         *    functions like Math.sin(), Math.cos(), and Math.pow().
         *
         * 3. Basic If-Else Comparison: If-else  statements are used
         *    with the (==)operator to determine whether both sides of the
         *    identity have the same value.
         *
         * 4. Handling Undefined Values: For Identity 2, the program uses the 
         *     (||)operator to identify angles of  90, 270, 
         *    -90,and -270. The calculation is not performed for these  
         *    angles because tangentand secant are undefined.
         */

        // PROBLEMANG KATOL SA ULO 5: WAVE PROPERTIES ANALYZER

        System.out.println();
        System.out.println("Problem 5: Wave Properties Analyzer");

        System.out.print("Enter amplitude: ");
        double amplitude = one.nextDouble();

        System.out.print("Enter frequency (Hz): ");
        double frequency = one.nextDouble();

        System.out.print("Enter phase shift (radians): ");
        double phaseShift = one.nextDouble();

        System.out.print("Enter time (seconds): ");
        double time = one.nextDouble();

        if (amplitude < 0) {

            System.out.println("Invalid amplitude.");

        } else if (frequency <= 0) {

            System.out.println("Invalid frequency. It must be greater than 0.");

        } else {

            // Wave formula:
            // y(t) = A sin(2πft + phase shift)

            double waveAngle =
                    2 * Math.PI * frequency * time
                    + phaseShift;

            double value =
                    amplitude * Math.sin(waveAngle);

            System.out.println();
            System.out.println("Instantaneous value: " + value);

            if (value == amplitude) {
                      System.out.println("The wave is at a PEAK.");

            } else if (value == -amplitude) {
                      System.out.println("The wave is at a TROUGH.");

            } else if (value == 0.0) {
                      System.out.println("The wave is at a ZERO-CROSSING.");

            } else {

                System.out.println("The wave is not at a peak, trough, or zero-crossing.");
            }

            // Period = 1 / frequency
            double period = 1 / frequency;
            System.out.println("Wave period: " + period + " seconds");

        /*
         * Process Explanation / Critical Thinking:
         *
         * 1. Input Validation: First I made sure that amplitude and frequency   
         *    entered by the user valid. I used an if-else statement so the program
            can stop and display an appropriate message if the values are incorrect.
         *
         * 2. Calculating Wave Value: After checking the inputs,the program calculates
         *    the wave value based on the given amplitude,frequency,and time. I used
         * the sine function through Math.sin() to determine the wave's position at 
            the specific moment.
         * 3. Basic Equality Check:I used if-else statements and the == operator 
         *    to check wether the calculated wave value is exactly at it's peak,
         *    lowest point, or zero-crossing. In java,== is used to test wether
         *    two numeric values are equal.
         *
         * 4. Scope limitation: Because of small floating-point differences,
         *    The program may not recognize values that are very close as 
         *    exactly equal-.
         */

        one.close();
    }
}
}

    }
    


 
    
