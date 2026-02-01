package behavioural.mediator;

public interface IAuctionMediator {
    void registerBidder(IColleague colleague);
    void placeBid(IColleague colleague, int bidAmount);
    void closeAuction();
}
