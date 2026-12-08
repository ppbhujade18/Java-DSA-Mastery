public class VacationMoney { 
	/*
Problem Breakdown

• Initial State. You start with initial money M.
• Daily Events. Over N days (from day 0 to N-1):
	• You receive a daily income/payment \(Pay[i]\) (which can be 0 on some days).
	• You must pay a fixed daily hostel fee H and a daily train fare \(Fare[i]\).
• The One-Time Pass. At most once during the trip, you can pay a one-time cost C to buy a pass. From that day onward (including the day you buy it),
   your train fare is halved, rounded up: \(\lceil Fare[i] / 2 \rceil\).
• Constraint & Goal. Your balance cannot drop below 0 on any day. Find the maximum money remaining after day N-1 
  (or return -1 if it is impossible to survive all N days).
  
 */
/*
 * Problem: Infosys Coding Assessment (Vacation Money Optimizer)
 * Date: Dec 7, 2026  
 * 
 * EXAM POST-MORTEM:
 * During the exam, I failed all test cases due to an ArrayIndexOutOfBoundsException 
 * (using exp[i+1] instead of just updating a single variable). I also mutated 
 * the input array by halving the 'fare' array in place. 
 * 
 * LESSON LEARNED: 
 * 1. Never try to store day-by-day history in an array unless asked. Just use a running variable.
 * 2. Never mutate input arrays.
 * 3. Trace the loop on paper before typing.
 */
    public static long maxHoldMoney(int N, int M, int C, int H, int[] pay, int[] fare) {
    // 1. Buy the railcard initially
        long currentMoney = M - C; 
    
    // 2. Loop through the days, updating the SINGLE variable
        for (int i = 0; i < N; i++) {

            currentMoney = currentMoney + pay[i]; // Morning pay
        
            currentMoney = currentMoney - H; // Hostel charge
        
        // If railcard is bought, fare is halved
        
            if (C != 0) {
                currentMoney = currentMoney - (fare[i] / 2);
            } else {
                currentMoney = currentMoney - fare[i];
            }
        }
        return currentMoney;
    }
    public static void main(String[] args) {

        //40-10=30 >> D1>>30 -5=25-5=20 || D2>> 20 -5=15-4=11 || D3 >> 11 - 5 = 6 -3 = 3
        int N =3;
        int pay [] = {0,0,0};
        int fare [] = {10,8,6};
        int H = 5;
        int C = 10;
        int M = 40;
        System.out.println(maxHoldMoney(N, M, C, H, pay, fare));

    }
    
}
