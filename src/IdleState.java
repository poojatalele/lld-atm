class IdleState extends BaseATMState {
    @Override
    public void insertCard(ATMContext context, Card card) {
        System.out.println("Card inserted. Please enter PIN.");
        context.setCurrentCard(card);
        context.setState(new CardInsertedState());
    }
}