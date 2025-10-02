public class MaximumUnderscore {
    public static void main(String[] args) {
        String str="_--_";
        int len=str.length();
        int result=0;
//
        int count = 0;

        // Iterate through all possible first '-' positions
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '-') {
                // For each first '-', iterate through possible '_' positions after i
                for (int j = i + 1; j < str.length(); j++) {
                    if (str.charAt(j) == '_') {
                        // For each '_', iterate through possible '-' positions after j
                        for (int k = j + 1; k < str.length(); k++) {
                            if (str.charAt(k) == '-') {
                                count++;
                            }
                        }
                    }
                }
            }
        }
        System.out.println(count);

    }
}
