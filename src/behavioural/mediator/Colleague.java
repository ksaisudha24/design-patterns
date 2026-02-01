package behavioural.mediator;

public class Colleague implements IColleague {
    IAuctionMediator auctionMediator;
    private final String name;

    public Colleague(IAuctionMediator auctionMediator, String name) {
        this.auctionMediator = auctionMediator;
        this.name = name;
        auctionMediator.registerBidder(this);
    }

    @Override
    public void placeBid(int bidAmount) {
        auctionMediator.placeBid(this, bidAmount);
    }

    @Override
    public void receiveNotification(int bid) {
        System.out.println("Received bid notification for " + this.getName() + " of bid " + bid);
    }

    @Override
    public String getName() {
        return this.name;
    }
}
