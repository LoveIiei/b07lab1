public class Polynomial {
  double[] Coefficients;

  public Polynomial(){
    Coefficients = new double[1];
    Coefficients[0] = 0;
  }

  public Polynomial(double[] nums){
    Coefficients = new double[nums.length];
    for (int i = 0; i < nums.length; i++) {
      Coefficients[i] = nums[i]; 
    }
  }

  public Polynomial add(Polynomial equation1){
    int higher_length = this.Coefficients.length;
    if (equation1.Coefficients.length > higher_length) {
      higher_length = equation1.Coefficients.length;
    }
    double[] new_Coefficients = new double[higher_length];
    for (int i = 0; i < higher_length; i++) {
      double value1;
      double value2;
      if (i < this.Coefficients.length){
          value1 = this.Coefficients[i];
      } else {
          value1 = 0;
      }
      if (i < equation1.Coefficients.length){
          value2 = equation1.Coefficients[i];
      } else {
        value2 = 0;
      }
      new_Coefficients[i] = value1 + value2;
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
