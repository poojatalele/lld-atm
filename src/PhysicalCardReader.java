class PhysicalCardReader implements CardReader {
    @Override
    public Card readCard() {
        System.out.println("Reading card...");
        return new Card("1234-5678-9012-3456", "BANK001");
    }

    @Override
    public void ejectCard() {
        System.out.println("Ejecting card...");
    }
}