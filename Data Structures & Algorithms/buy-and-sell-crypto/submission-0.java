class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length < 2) {
        return 0;
    }

    Stack<Integer> s = new Stack<>();
    int profit = 0;

    for (int price : prices) {
        if (s.isEmpty() || price < s.peek()) {
            s.push(price);
        } else {
            profit = Math.max(profit, price - s.peek());
        }
    }

        return profit;
    }
}
