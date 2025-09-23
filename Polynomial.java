public class Polynomial {
  double[] Coefficients;
  int[] Exponents;

  public Polynomial(){
    Coefficients = new double[1];
    Exponents =new int[1];
    Coefficients[0] = 0;
    Exponents[0] = 0;
  }

  public Polynomial(double[] nums, int[] powers){
    Coefficients = new double[nums.length];
    Exponents = new int[powers.length];
    for (int i = 0; i < nums.length; i++) {
      Coefficients[i] = nums[i]; 
      Exponents[i] = powers[i];
    }
  }

  public Polynomial add(Polynomial equation1){
    int higher_length = this.Coefficients.length;
    if (equation1.Coefficients.length > higher_length) {
      higher_length = equation1.Coefficients.length;
    }
    double[] new_Coefficients = new double[higher_length];
    int[] new_Exponents = new int[higher_length];
    double value1;
    double value2;
    int e_value1, e_value2;
    for (int i = 0; i < higher_length; i++) {
      if (i < this.Coefficients.length){
          value1 = this.Coefficients[i];
          e_value1 = this.Exponents[i];
      } else {
          value1 = 0;
          e_value1 = -1;
      }
      if (i < equation1.Coefficients.length){
          value2 = equation1.Coefficients[i];
          e_value2 = equation1.Exponents[i];
      } else {
        value2 = 0;
        e_value2 = -1;
      }
      new_Coefficients[i] = value1 + value2;
      if (e_value1 == e_value2 && e_value1 != -1) {
        new_Exponents[i] = e_value1;
      } else if (e_value1 == e_value2 && e_value2 != -1) {
        new_Exponents [i] = e_value2;
      }
    }
    Polynomial new_Polynomial = new Polynomial(new_Coefficients);
    return new_Polynomial;
  }

  public double evaluate(double num){
    double ans = 0.0;
    ans = ans + this.Coefficients[0];
    for (int i = 1; i < this.Coefficients.length; i++) {
      ans = ans + (this.Coefficients[i] * Math.pow(num, i));
    }
    return ans;
  }

  public boolean hasRoot(double num){
    return (evaluate(num) == 0);
  }
}
