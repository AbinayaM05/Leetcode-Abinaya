// Last updated: 12/21/2026, 10:26:37 AM
1class MyHashSet {
2    private boolean[] mp;
3
4    public MyHashSet() {
5        mp = new boolean[1000001];
6        Arrays.fill(mp, false);
7    }
8
9    public void add(int key) {
10        mp[key] = true;
11    }
12
13    public void remove(int key) {
14        mp[key] = false;
15    }
16
17    public boolean contains(int key) {
18        return mp[key];
19    }
20}