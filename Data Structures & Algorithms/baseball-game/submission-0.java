class Solution {
    public int calPoints(String[] operations) {
        List<Integer> record = new ArrayList<>();
        
        for (String op : operations) {
            int n = record.size();
            
            if (op.equals("+")) {
                record.add(record.get(n - 1) + record.get(n - 2));
            } else if (op.equals("D")) {
                record.add(record.get(n - 1) * 2);
            } else if (op.equals("C")) {
                record.remove(n - 1);
            } else {
                // Convert string integer to int and add to record
                record.add(Integer.parseInt(op));
            }
        }
        
        // Sum all remaining elements in the record
        int totalSum = 0;
        for (int score : record) {
            totalSum += score;
        }
        
        return totalSum;
        
    }
}