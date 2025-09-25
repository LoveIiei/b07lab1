import java.io.File;                  // Import the File class
import java.io.FileNotFoundException; // Import this class to handle errors
import java.io.IOException;
import java.util.Scanner;             // Import the Scanner class to read text files
import java.io.FileWriter;
import java.util.Arrays;

public class Polynomial {
  double[] Coefficients;
  int[] Exponents;

  public Polynomial(){
    Coefficients = new double[1];
    Exponents = new int[1];
  }

  public Polynomial(double[] nums, int[] powers){
    Coefficients = new double[nums.length];
    Exponents = new int[powers.length];
    for (int i = 0; i < nums.length; i++) {
      Coefficients[i] = nums[i]; 
      Exponents[i] = powers[i];
    }
  }

  public Polynomial(File equation){
      this.Coefficients = new double[1024];
      this.Exponents = new int[1024];
      try (Scanner reader = new Scanner(equation)){
          String data =  reader.next();
          boolean[] operators = new boolean[data.length()];
          int counter = 0;
          for (int i = 1; i < data.length(); i++) {
              if (data.charAt(i) == '-'){
                  operators[counter] = true;
                  counter++;
              } else if (data.charAt(i) == '+'){
                  operators[counter] = false;
                  counter++;
              }
          }
          String[] nums = data.split("[+-]");
          System.out.println(data);
          String[] infos;
          for (int w = 0; w < nums.length; w++) {
              double operator = 1.0;
              if (w > 0 && operators[w-1]){
                  operator = -1.0;
              }
              if (nums[w].contains("x")) {
                  infos = nums[w].split("x");
                  this.Coefficients[w] = Double.parseDouble(infos[0]) * operator;
                  this.Exponents[w] = Integer.parseInt(infos[1]);
              } else {
                  this.Coefficients[w] = Double.parseDouble(nums[w]);
              }
          }
          this.CleanUp();
      } catch (FileNotFoundException e){
          System.out.println("An Error Occured");
          e.printStackTrace();
      }
  }

  // This method is used to clean up the trailing zeros
  public void CleanUp(){
      int counter = 0;
      for (int i = 0; i < this.Coefficients.length; i++) {
          if (this.Coefficients[i] == 0.0 && this.Exponents[i] == 0) {
              counter++;
          } else {
              counter = 0;
          }
          if (counter == 3){
              this.Coefficients = Arrays.copyOfRange(this.Coefficients, 0, i-2);
              this.Exponents = Arrays.copyOfRange(this.Exponents, 0, i-2);
              break;
          }
      }
  }

  // This method is used to print the information about a Polynomail for debug
  public void PrintPolynomail(){
      for (int i = 0; i < this.Coefficients.length; i++) {
          System.out.println("num: "+this.Coefficients[i]+ " ex: "+this.Exponents[i]);
      }
  }

  // This method is used to check if an array contains a number
  public int Contains(int[] nums, int num){
    for (int i = 0; i < nums.length; i++) {
        if (nums[i] == num){
            return i;
        }
    }
    return -1;
  }

  public Polynomial add(Polynomial equation1){
    boolean whohigh = true;
    int higher_length = this.Coefficients.length;
    int lower_length = equation1.Coefficients.length;
    if (higher_length < equation1.Coefficients.length) {
        higher_length = equation1.Coefficients.length;
        lower_length = this.Coefficients.length;
        whohigh = false;
    }
    double[] Solution_Coefficient = new double[higher_length+lower_length];
    int[] Solution_Exponents = new int[higher_length+lower_length];
    int index;
      for (int i = 0; i < lower_length; i++) {
          if (whohigh){
              index = Contains(this.Exponents, equation1.Exponents[i]);
              if (index != -1){
                  Solution_Coefficient[i] = this.Coefficients[index] + equation1.Coefficients[i];
                  Solution_Exponents[i] = equation1.Exponents[i];
              } else {
                  Solution_Coefficient[i] = equation1.Coefficients[i];
                  Solution_Exponents[i] = equation1.Exponents[i];
              }
          } else {
              index = Contains(equation1.Exponents, this.Exponents[i]);
              if (index != -1){
                  Solution_Coefficient[i] = this.Coefficients[i] + equation1.Coefficients[index];
                  Solution_Exponents[i] = this.Exponents[i];
              } else {
                  Solution_Coefficient[i] = this.Coefficients[i];
                  Solution_Exponents[i] = this.Exponents[i];
              }
          }
      }
      for (int j = 0; j < higher_length; j++) {
          if (whohigh) {
              index = Contains(Solution_Exponents, this.Exponents[j]);
              if (index == -1) {
                  Solution_Coefficient[lower_length+j] = this.Coefficients[j];
                  Solution_Exponents[lower_length+j] = this.Exponents[j];
              }
          } else {
              index = Contains(Solution_Exponents, equation1.Exponents[j]);
              if (index == -1) {
                  Solution_Coefficient[lower_length+j] = equation1.Coefficients[j];
                  Solution_Exponents[lower_length+j] = equation1.Exponents[j];
              }
          }
      }
      return new Polynomial(Solution_Coefficient, Solution_Exponents);
  }

  public Polynomial multiply(Polynomial equation1){
    int total_length = this.Coefficients.length * equation1.Coefficients.length;
    double[] Solution_Coefficient = new double[total_length];
    int[] Solution_Exponent = new int[total_length];
    Polynomial solution = new Polynomial(Solution_Coefficient, Solution_Exponent);
    double[] Round_Coefficient;
    int[] Round_Exponent;
      for (int i = 0; i < this.Coefficients.length; i++) {
          Round_Coefficient = new double[1];
          Round_Exponent = new int[1];

          for (int j = 0; j < equation1.Coefficients.length; j++) {
              Round_Coefficient[0] = this.Coefficients[i] * equation1.Coefficients[j];
              Round_Exponent[0] = this.Exponents[i] + equation1.Exponents[j];

              Polynomial round = new Polynomial(Round_Coefficient, Round_Exponent);
              solution = solution.add(round);
          }
      }
      return solution;
  }

  public double evaluate(double num){
    double ans = 0.0;
    for (int i = 0; i < this.Coefficients.length; i++) {
      ans = ans + (this.Coefficients[i] * Math.pow(num, this.Exponents[i]));
    }
    return ans;
  }

  public boolean hasRoot(double num){
    return (evaluate(num) == 0);
  }

  public void saveToFile(String fileName){
      try {
          FileWriter myWriter = new FileWriter(fileName, true);
          for (int i = 0; i < this.Coefficients.length; i++) {
              if (i != 0) {
                  if (this.Coefficients[i] >= 0.0){
                      myWriter.write('+');
                  }
              }
              myWriter.write(String.format("%.2f", this.Coefficients[i]));
              if (this.Exponents[i] > 0){
                  myWriter.write('x');
                  myWriter.write(Integer.toString(this.Exponents[i]));
              }
          }
          myWriter.close();
          System.out.println("Successfully wrote to the file.");
      } catch (IOException e) {
          System.out.println("An error occurred.");
          e.printStackTrace();
      }
  }
}
