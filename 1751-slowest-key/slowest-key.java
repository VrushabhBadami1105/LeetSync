
class Solution {
    public char slowestKey(int[] releaseTimes, String keysPressed) {

        int max = releaseTimes[0];
        char result = keysPressed.charAt(0);

        for (int i = 1; i < releaseTimes.length; i++) {

            int duration = releaseTimes[i] - releaseTimes[i - 1];

            if (duration > max ||
                (duration == max && keysPressed.charAt(i) > result)) {

                max = duration;
                result = keysPressed.charAt(i);
            }
        }

        return result;
    }
}