package benavioral;

public class NewsShannel implements Observer {
    private String name;

    public NewsShannel(String name) {
        this.name = name;
    }

    @Override
    public void update(String news) {
        System.out.println(name + " received news: " + news);
    }
}