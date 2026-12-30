class Twitter {
    private Map<Integer, Set<Integer>> userFollowers = new HashMap<>();
    private Map<Integer, Queue<int[]>> userTweets = new HashMap<>();
    private int timeCounter = 0;

    public Twitter() {
    }
    
    public void postTweet(int userId, int tweetId) {
        timeCounter++;
        Queue<int[]> tweets = userTweets.getOrDefault(userId, new ArrayDeque<>());
        tweets.offer(new int[]{timeCounter, tweetId});
        if(tweets.size() > 10){
            tweets.poll();
        }
        userTweets.put(userId, tweets);
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> recentFeeds = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        Set<Integer> followers = userFollowers.getOrDefault(userId, new HashSet<>());
        followers.add(userId);
        List<Integer> feeds = new ArrayList<>();
        for(int id: followers){
            Queue<int[]> tweets = userTweets.getOrDefault(id, new ArrayDeque<>());
            for(int[] tweet: tweets){
                recentFeeds.offer(tweet);
            }
        }

        for(int i=0;i<10;i++){
            if(recentFeeds.isEmpty()){
                break;
            }
            int[] tweet = recentFeeds.poll();
            feeds.add(tweet[1]);
        }
        return feeds;
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId == followeeId){
            return;
        }
        Set<Integer> followers = userFollowers.getOrDefault(followerId, new HashSet<>());
        followers.add(followeeId);
        userFollowers.put(followerId, followers);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followerId == followeeId){
            return;
        }
        Set<Integer> followers = userFollowers.get(followerId);
        if(!followers.isEmpty()){
            followers.remove(followeeId);
            userFollowers.put(followerId, followers);
        }
    }
}
