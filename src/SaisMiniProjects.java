import java.util.*;

import java.util.*;

public class SaisMiniProjects{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int balance = scan.nextInt();
        int N = scan.nextInt();
        scan.nextLine();

        // Track commits and transactions
        List<Integer> read=new ArrayList<>();
        Map<Integer, Integer> commits = new HashMap<>();
        List<Integer> transactions = new ArrayList<>();
        Set<Integer> committedTransactions = new HashSet<>();

        int transactionCount = 0;
        int commitCount = 0;

        for (int i = 0; i < N; i++) {
            String task = scan.nextLine().trim();
            if (task.isEmpty()) continue;

            if (task.equals("read")) {
                read.add(balance);
            }
            else if (task.equals("commit")) {
                commits.put(++commitCount, balance);
                for (int t = 1; t <= transactionCount; t++) {
                    committedTransactions.add(t);
                }
            }
            else {
                String[] parts = task.split(" ");
                String op = parts[0];
                int num = Integer.parseInt(parts[1]);

                if (op.equals("credit")) {
                    transactionCount++;
                    balance += num;
                    transactions.add(num);
                }
                else if (op.equals("debit")) {
                    transactionCount++;
                    balance -= num;
                    transactions.add(-num);
                }
                else if (op.equals("abort")) {
                    int idx = num;
                    if (!committedTransactions.contains(idx) && idx <= transactions.size()) {
                        int delta = transactions.get(idx - 1);
                        balance -= delta;
                        transactions.set(idx - 1, 0);
                    }
                }
                else if (op.equals("rollback")) {
                    int commitId = num;
                    if (commits.containsKey(commitId)) {
                        balance = commits.get(commitId);
                    }
                }
            }
        }

        for(int i:read){
            System.out.println(i);
        }
    }
}
