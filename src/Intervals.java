import java.util.*;

public class Intervals {
    public static void main(String[] args) {
        int[][] intervals={{1,2},{5,12},{13,15}};
        int[] newInterval={4,8};
        List<List<Integer>> merged=new ArrayList<>();
        int i=0;
        while(i<intervals.length && intervals[i][1]<newInterval[0]){
            merged.add(Arrays.asList(intervals[i][0],intervals[i][1]));
            ++i;
        }

        while(i<intervals.length && intervals[i][0]<=newInterval[1]){
            newInterval[0]=Math.min(intervals[i][0],newInterval[0]);
            newInterval[1]=Math.max(intervals[i][1],newInterval[1]);
            ++i;
        }
        merged.add(Arrays.asList(newInterval[0],newInterval[1]));
        while(i<intervals.length){
            merged.add(Arrays.asList(intervals[i][0],intervals[i][1]));
            ++i;
        }

        System.out.println(merged);
    }
}
