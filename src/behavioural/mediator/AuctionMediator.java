package behavioural.mediator;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class AuctionMediator implements IAuctionMediator {
    private List<IColleague> bidders = new ArrayList<>();
    int currentHighestBid = 0;
    IColleague currentHighestBidder;

    @Override
    public void registerBidder(IColleague colleague) {
        System.out.println("Registering bidder: " + colleague.getName());
        bidders.add(colleague);
    }

    @Override
    public void placeBid(IColleague colleague, int bidAmount) {
        if (bidAmount <= currentHighestBid) {
            System.out.println("Too low bid amount.");
            return;
        }
        currentHighestBid = bidAmount;
        currentHighestBidder = colleague;

        for (IColleague colleague1: bidders) {
            if (!Objects.equals(colleague1.getName(), colleague.getName())) {
                colleague1.receiveNotification(currentHighestBid);
            }
        }
    }

    @Override
    public void closeAuction() {
        System.out.println("Closing auction! HighestBidder: " + currentHighestBidder.getName() + " with bid: " + currentHighestBid);
    }
}
