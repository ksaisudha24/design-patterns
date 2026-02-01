package behavioural.mediator;

public class MediatorClient {
    public static void main(String[] args) {
        IAuctionMediator auctionMediator = new AuctionMediator();
        IColleague colleague1 = new Colleague(auctionMediator, "C1");
        IColleague colleague2 = new Colleague(auctionMediator, "C2");
        IColleague colleague3 = new Colleague(auctionMediator, "C3");

        colleague2.placeBid(4000);
        colleague3.placeBid(5000);
        colleague1.placeBid(2000);

        auctionMediator.closeAuction();
    }
}
