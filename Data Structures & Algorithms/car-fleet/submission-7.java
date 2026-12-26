class Solution {

    public int carFleet(int target, int[] position, int[] speed) {
        
        Integer[] car = new Integer[position.length];
        for (int i = 0; i < position.length; i++) {
            car[i] = i;
        }

        Arrays.sort(car, (a,b) -> Integer.compare(position[a], position[b]));

        double[] time = new double[position.length];

        for (int i = 0; i < position.length; i++) {
            time[i] = (double) (target - position[i])/ (double) speed[i];
        }

        int fleets = 0;
        double prevTime = -1;

        for (int j = position.length - 1; j >= 0; j--) {
            int i = car[j];
            if (time[i] > prevTime) {
                fleets++;
                prevTime = time[i];
            }
        }

        return fleets;
    }
}
