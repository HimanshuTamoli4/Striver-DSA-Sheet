class 08Minimum_Amount_of_Time_to_Collect_Garbage {
    public int garbageCollection(String[] garbage, int[] travel) {
               int pickP = 0, pickM = 0, pickG = 0;
        int lastP = 0, lastM = 0, lastG = 0;

        for (int i = 0; i < garbage.length; i++) {
            String curr = garbage[i];
            for (int j = 0; j < curr.length(); j++) {
                char ch = curr.charAt(j);
                if (ch == 'P') {
                    pickP++;
                    lastP = i;
                } else if (ch == 'G') {
                    pickG++;
                    lastG = i;
                } else if (ch == 'M') {
                    pickM++;
                    lastM = i;
                }
            }
        }

        int travelP = 0, travelG = 0, travelM = 0;
        for (int i = 0; i < lastP; i++) travelP += travel[i];
        for (int i = 0; i < lastG; i++) travelG += travel[i];
        for (int i = 0; i < lastM; i++) travelM += travel[i];

        return (pickP + travelP) + (pickG + travelG) + (pickM + travelM);
    }
}