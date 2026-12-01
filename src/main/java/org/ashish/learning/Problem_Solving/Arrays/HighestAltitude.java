package org.ashish.learning.Problem_Solving.Arrays;

public class HighestAltitude {
    static void main() {
        int[] gain = {-5,1,5,0,-7};
        int result = highestAltitude(gain);
        System.out.println(result);
    }

    static int highestAltitude(int[] nums){
        int altitude = 0;
        int highestAltitude = 0;

        for(int change : nums){
            altitude += change;
            highestAltitude = Math.max(altitude, highestAltitude);
        }
        return highestAltitude;
    }
}
