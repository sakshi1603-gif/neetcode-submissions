class Twitter {
    class Tweet {
        int tweetId;
        int timestamp;

        Tweet(int tweetId, int timestamp) {
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    }

    HashMap<Integer, HashSet<Integer>> following;
    HashMap<Integer, List<Tweet>> tweets;

    int timestamp;

    public Twitter() {
        following = new HashMap<>();
        tweets = new HashMap<>();
        timestamp = 0;
    }

    public void postTweet(int userId, int tweetId) {
        timestamp++;
        Tweet tweet = new Tweet(tweetId, timestamp);
        List<Tweet> ownTweet = tweets.getOrDefault(userId, new ArrayList<>());
        ownTweet.add(tweet);
        tweets.put(userId, ownTweet);
    }

    public List<Integer> getNewsFeed(int userId) {
        List<Tweet> allTweets = new ArrayList<>();

        // 1. Include user's own tweets
        List<Tweet> ownTweets = tweets.getOrDefault(userId, new ArrayList<>());
        allTweets.addAll(ownTweets);

        // 2. Get users whom this user follows
        HashSet<Integer> followedUsers = following.getOrDefault(userId, new HashSet<>());

        // 3. Collect their tweets
        for (int followedUser : followedUsers) {
            List<Tweet> userTweets = tweets.getOrDefault(followedUser, new ArrayList<>());

            allTweets.addAll(userTweets);
        }

        // 4. Sort by timestamp (newest first)
        allTweets.sort((a, b) -> b.timestamp - a.timestamp);

        // 5. Extract latest 10 tweet IDs
        List<Integer> feed = new ArrayList<>();

        for (int i = 0; i < Math.min(10, allTweets.size()); i++) {
            feed.add(allTweets.get(i).tweetId);
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        HashSet<Integer> ownFollowing = following.getOrDefault(followerId, new HashSet<>());

        ownFollowing.add(followeeId);

        following.put(followerId, ownFollowing);
    }

    public void unfollow(int followerId, int followeeId) {
        HashSet<Integer> ownFollowing = following.getOrDefault(followerId, new HashSet<>());

        ownFollowing.remove(followeeId);

        following.put(followerId, ownFollowing);
    }
}
