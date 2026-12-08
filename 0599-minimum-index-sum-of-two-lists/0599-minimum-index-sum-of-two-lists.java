class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        List<String> arr = new ArrayList<String>();
        int minIndex =Integer.MAX_VALUE;
        for(int i=0;i<list1.length;i++){
            for(int j=0;j<list2.length;j++){
                if(list1[i].equals(list2[j])){
                    if((i+j)<minIndex){
                        arr.clear();
                        minIndex=i+j;
                        arr.add(list1[i]);
                    }else if((i+j)==minIndex){
                        arr.add(list1[i]);
                    }
                }
            }
        }
        String[] listResult = arr.toArray(new String[0]);
        return listResult;
    }
}