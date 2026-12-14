class Twitter {
    
    class Tweet {
        int tweetId;
        int time ;
      Tweet(int tweetId, int time ){
        this.tweetId = tweetId;
        this.time = time;
        }
    }

    Map<Integer, List<Tweet>> tweets;
    Map<Integer, Set<Integer>> following;
    int time;

    public Twitter() {
        tweets = new HashMap<>();
        following = new HashMap<>();
        time = 0;
    }
    
    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId , new ArrayList<>());
        tweets.get(userId).add(new Tweet(tweetId , time ++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a,b) -> b.time - a.time);

        if(tweets.containsKey(userId)){
            for(Tweet tweet : tweets.get(userId)){
                pq.offer(tweet);
            }
        }

        if(following.containsKey(userId)){
            for(int followee : following.get(userId)){
                if(tweets.containsKey(followee)){
                    for(Tweet tweet : tweets.get(followee)){
                        pq.offer(tweet);
                    }
                }
            }
        }

        List<Integer> res = new ArrayList<>();

        while(!pq.isEmpty() && res.size() < 10){
            res.add(pq.poll().tweetId);
        }

        return res;
    }
    
    public void follow(int followerId, int followeeId) {
        if( followerId == followeeId)
            return;
        
        following.putIfAbsent(followerId , new HashSet<>());
        following.get(followerId).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(following.containsKey(followerId)){
            following.get(followerId).remove(followeeId);
        }
    }
}
