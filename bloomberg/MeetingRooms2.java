import java.util.*;

// In case of no interval should we return 0
// giving prioti to closing then opening

public class MeetingRooms2 {

    public int minMeetingRooms(int[][] intervals) {
        int n = intervals.length;
        int[] startTime = new int[n];
        int[] endTime = new int[n];
        int counter = 0;
        for (int[] interval : intervals) {
            startTime[counter] = interval[0];
            endTime[counter] = interval[1];
            counter++;
        }

        Arrays.sort(startTime);
        Arrays.sort(endTime);

        int maxRooms = 0, rooms = 0, start = 0, end = 0;
        while (start < n && end < n) {
            if (startTime[start] == endTime[end]) {
                start++;
                end++;
            } else if (startTime[start] < endTime[end]) {
                rooms++;
                maxRooms = Math.max(maxRooms, rooms);
                start++;
            } else {
                rooms--;
                end++;
            }
        }

        return maxRooms;
    }

    public static void main(String[] args) {
        MeetingRooms2 sol = new MeetingRooms2();

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 0, 30 }, { 5, 10 }, { 15, 20 } }));
        // 2

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 7, 10 }, { 2, 4 } }));
        // 1

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 1, 5 }, { 2, 6 }, { 3, 7 } }));
        // 3

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 1, 5 }, { 5, 10 }, { 10, 15 } }));
        // 1

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 1, 10 }, { 1, 10 }, { 1, 10 } }));
        // 3

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 1, 10 } }));
        // 1

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 5, 10 }, { 0, 5 }, { 3, 7 } }));
        // 2

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 1, 100 }, { 2, 3 }, { 4, 5 }, { 6, 7 } }));
        // 2

        System.out.println(sol.minMeetingRooms(
                new int[][] { { 1, 4 }, { 2, 4 }, { 4, 8 }, { 4, 9 } }));
        // 2
    }
}