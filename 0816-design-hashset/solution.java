class MyHashSet {
    ArrayList<Integer> set;


    public MyHashSet() {
        set = new ArrayList<>();
    }
    
    public void add(int key) {
        boolean isContains = contains(key);
        if(!isContains){
            set.add(key);
        }
        
        
    }
    
    public void remove(int key) {
        boolean isContains = contains(key);
        if(isContains){
            set.remove(Integer.valueOf(key));
        }
    }
    
    public boolean contains(int key) {
        boolean isContains = false;

        for(int i : set){
            if(i == key){
                isContains = true;
                return isContains;
            }
        }
        return isContains;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */
