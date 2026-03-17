public class FrogJump {

  public static int frogJump(int[] steps) {
    int n = steps.length;
    if(n == 1) return 0;
    if (n == 2) return Math.abs(steps[1] - steps[0]);
    int[] dp = new int[n];
    dp[0] = 0;
    dp[1] = Math.abs(steps[1] - steps[0]);
    for(int i = 2; i < n; i++){
      int jump1 = dp[i-1] + Math.abs(steps[i] - steps[i-1]);
      int jump2 = dp[i-2] + Math.abs(steps[i] - steps[i-2]);
      dp[i] = Math.min(jump1, jump2);
    }
    return dp[n-1];
  }

  public static void main(String[] args) {
    int[] steps1 = {10,20,30,10};
    System.out.println(frogJump(steps1)); // Expected: 20 (10->30->10)
    int[] steps2 = {30,10,60,10,60,50};
    System.out.println(frogJump(steps2)); // Expected: 60
  }
}
