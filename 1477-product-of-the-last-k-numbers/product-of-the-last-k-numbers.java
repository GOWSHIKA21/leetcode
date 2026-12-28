class ProductOfNumbers {

    ArrayList<Integer> arr = new ArrayList<>();

    public ProductOfNumbers() {
    }

    public void add(int num) {
        arr.add(num);
    }

    public int getProduct(int k) {

        int product = 1;

        for (int i = arr.size() - k; i < arr.size(); i++) {
            product *= arr.get(i);
        }

        return product;
    }
}