class CardInsertedState extends BaseATMState {
    @Override
    public void enterPin(ATMContext context, String pin) {
        if (context.getBankService().validatePin(context.getCurrentCard().getCardNumber(), pin)) {
            System.out.println("PIN validated successfully");
            context.setState(new AuthenticatedState());
        } else {
            System.out.println("Invalid PIN. Please try again.");
            context.incrementPinAttempts();
            if (context.getPinAttempts() >= 3) {
                System.out.println("Too many invalid attempts. Card blocked.");
                context.getCurrentCard().setBlocked(true);
                ejectCard(context);
            }
        }
    }
}