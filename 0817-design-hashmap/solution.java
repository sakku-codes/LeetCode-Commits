class MyHashMap {
    ArrayList<ArrayList<Integer>> map;

    public MyHashMap() {
        map = new ArrayList<>(); 
    }
    
    public void put(int key, int value) {
        
        for(ArrayList<Integer> row : map){
            if(row.get(0) == key){
                row.set(1,value);
                return;
            }
        }

        ArrayList<Integer> rowN = new ArrayList<>();
            
        rowN.add(key);
        rowN.add(value);
            
        map.add(rowN);
        

    }
    
    public int get(int key) {
        for(ArrayList<Integer> row : map){
            if(row.get(0) == key){
                return row.get(1);
            }
        }
        return -1;
    }
    
    public void remove(int key) {
        for(int i = 0; i < map.size(); i++){
            if(map.get(i).get(0) == key){
                map.remove(i);
                break;
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */
