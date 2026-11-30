class Solution {
    public int lastStoneWeight(int[] stones) {
        List<Integer> heap = new ArrayList<>();
        for (int stone: stones) {
            heap.add(stone);
        }
        heap.sort(Collections.reverseOrder());
        int stone1;
        int stone2;
        int smashedStone;
        while (heap.size() > 1) {
            stone1 = heap.remove(0);
            stone2 = heap.remove(0);
            if (stone1 < stone2) {
                smashedStone = stone2 - stone1;
                heap.add(smashedStone);
            } else if (stone1 > stone2) {
                smashedStone = stone1 - stone2;
                heap.add(smashedStone);
            }
            heap.sort(Collections.reverseOrder());
        }
    if (heap.isEmpty()) return 0;
    else return heap.get(0);
    }
}
