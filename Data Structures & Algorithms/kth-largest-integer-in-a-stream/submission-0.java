class KthLargest {
    int k;
    List<Integer> heap;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        heap = new ArrayList<>();
        for (int num : nums) {
            heap.add(num);
        }
    }
    
    public int add(int val) {
        heap.add(val);
        Collections.sort(heap);
        return heap.get(heap.size() - k);
    }
}
