package benavioral;

public class ObserverDemo {
    public static void main(String[] args) {
        NewsAgency agency = new NewsAgency();
        NewsShannel channel1 = new NewsShannel("CNN");
        NewsShannel channel2 = new NewsShannel("BBC");

        agency.registerObserver(channel1);
        agency.registerObserver(channel2);

        agency.setNews("Breaking: New Java pattern learned!");
    }
}