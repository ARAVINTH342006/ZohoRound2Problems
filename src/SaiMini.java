import java.util.*;

public class SaiMini {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int balance=scan.nextInt();
        int NumberOfTask=scan.nextInt();

        List<Integer> read=new ArrayList<>();
        Set<Integer> CommitTransaction=new HashSet<>();
        List<Integer> transcationList=new ArrayList<>();
        Map<Integer,Integer> commit=new HashMap<>();
        int transcation=0;
        int commitCount=0;
        for(int task=1;task<=NumberOfTask;++task){
            String currentTask=scan.nextLine();
            if(currentTask.equals("read")){
                read.add(balance);
            }
            else if(currentTask.equals("commit")){
                
             }
            else{
                String[] split_task=currentTask.split(" ");
                String ourTask=split_task[0];
                int num=Integer.parseInt(split_task[1]);
                switch (ourTask){
                    case "debit"->{
                        balance-=num;
                        transcationList.add(num);
                    }
                    case "credit"->{
                        balance+=num;
                        transcationList.add(-num);
                    }
                    case "abort"->{
                        if(!CommitTransaction.contains(num) && num<=transcation){
                            balance-= transcationList.get(num-1);
                        }
                    }
                    case "rollback"->{
                        if(commit.containsKey(num)){
                            balance=commit.get(num);
                            for(int i=num;i<commit.size()+num;++i){
                                if(commit.containsKey(num)){
                                    commit.remove(i);
                                }
                            }
                        }
                    }
                }


            }
        }
    }
}
