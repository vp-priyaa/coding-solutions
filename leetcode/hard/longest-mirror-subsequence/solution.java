class Solution {
    public int longestMirrorSubsequence(int[] nums) {
        int n = nums.length;
        int answer = 1; 
        for (int i = 0; i <= n; i++) {

            boolean[][][] tables = new boolean[3][26][1001];

            for (int t = 0; t < 3; t++) {
                int start, end;
                if (t == 0) { start = 0;     end = i; }  
                else if (t == 1) { start = i;     end = n; }   
                else { start = i + 1; end = n; } 
                tables[t][0][500] = true;
                for (int j = start; j < end; j++) {
                    int x = nums[j];
                    
                    for (int count = 24; count >= 0; count--) {
                        for (int s = 0; s < 1001; s++) {
                            if (tables[t][count][s]) {
                                int newSum = s + x;
                                if (newSum >= 0 && newSum < 1001) {
                                    tables[t][count + 1][newSum] = true;
                                }
                            }
                        }
                    }
                }
            }

        
            for (int type = 0; type < 2; type++) {
                if (type == 1 && i == n) continue;

                int best = 0;
                for (int count = 25; count >= 0 && best == 0; count--) {
                    for (int s = 0; s < 1001; s++) {
                        if (tables[0][count][s] && tables[1 + type][count][s]) {
                            best = count;
                            break;
                        }
                    }
                }

                int length = 2 * best + type;
                if (length > answer) answer = length;
            }
        }
        return answer;
    }
}