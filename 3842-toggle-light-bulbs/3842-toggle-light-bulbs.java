class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> l = new ArrayList<>(1);
        for(int i=0;i<bulbs.size();i++){
            int current=bulbs.get(i);
            if(l.contains(current)) continue;
            int count=0;
            for(int j=0;j<bulbs.size();j++){
                if(bulbs.get(j)==current){
                    count++;
                }
            }
            if(count%2==1){
                l.add(bulbs.get(i));
            }
        }
     Collections.sort(l);
        return l;
    }
}