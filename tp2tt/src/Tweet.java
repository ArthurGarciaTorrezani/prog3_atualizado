public class Tweet {
    private String tweetId;
    private String handLabel;
    private int userId;
    private Tweet prox;
    public Tweet(String tweetId, String handLabel, int userId ){
        this.tweetId = tweetId;
        this.handLabel = handLabel;
        this.userId = userId;
    }
    public String getTweetId(){
        return tweetId;
    }
    public String getHandLabel(){
        return handLabel;
    }
    public int getUserId(){
        return userId;
    }
    public Tweet getProx(){
        return prox;
    }
    public void setProx(Tweet tweet){
        this.prox = tweet;
    }
}
