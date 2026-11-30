class Solution {
    public int lastStoneWeight(int[] stones) {
        List<Integer> heap = Arrays.stream(stones).boxed() .collect(Collectors.toCollection(ArrayList::new));
        heap.sort(Collections.reverseOrder());

        while (heap.size() > 1) {
            int stone1 = heap.remove(0);
            int stone2 = heap.remove(0);
            if (stone1 < stone2) {
                int smashedStone = stone2 - stone1;
                heap.add(smashedStone);
                heap.sort(Collections.reverseOrder());
            } else if (stone1 > stone2) {
                int smashedStone = stone1 - stone2;
                heap.add(smashedStone);
                heap.sort(Collections.reverseOrder());
            }
        }
    if (heap.isEmpty()) return 0;
    else return heap.get(0);
    }
}
