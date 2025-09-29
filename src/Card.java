class Card {
    private String cardNumber;
    private String bankCode;
    private boolean isBlocked;

    public Card(String cardNumber, String bankCode) {
        this.cardNumber = cardNumber;
        this.bankCode = bankCode;
        this.isBlocked = false;
    }

    public String getCardNumber() { return cardNumber; }
    public String getBankCode() { return bankCode; }
    public boolean isBlocked() { return isBlocked; }
    public void setBlocked(boolean blocked) { this.isBlocked = blocked; }
}