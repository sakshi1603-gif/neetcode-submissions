
class Twitter {

    class Tweet {
        int tweetId;
        int timestamp;
        Tweet prev;

        Tweet(int tweetId, int timestamp) {
            this.tweetId = tweetId;
            this.timestamp = timestamp;
        }
    }

    HashMap<Integer, HashSet<Integer>> following;
    HashMap<Integer, Tweet> tweets;
    int timestamp;

    public Twitter() {
        following = new HashMap<>();
        tweets = new HashMap<>();
        timestamp = 0;
    }

    // Post a tweet
    public void postTweet(int userId, int tweetId) {

        Tweet tweet = new Tweet(tweetId, ++timestamp);

        tweet.prev = tweets.get(userId);

        tweets.put(userId, tweet);
    }

    // Get latest 10 tweets
    public List<Integer> getNewsFeed(int userId) {

        PriorityQueue<Tweet> pq =
            new PriorityQueue<>((a, b) ->
                Integer.compare(b.timestamp, a.timestamp));

        List<Integer> feed = new ArrayList<>();

        // Add user's own latest tweet
        if (tweets.containsKey(userId)) {
            pq.offer(tweets.get(userId));
        }

        // Add latest tweet of every followed user
        for (int followee :
             following.getOrDefault(userId, new HashSet<>())) {

            if (tweets.containsKey(followee)) {
                pq.offer(tweets.get(followee));
            }
        }

        // Extract latest 10 tweets
        while (!pq.isEmpty() && feed.size() < 10) {

            Tweet current = pq.poll();

            feed.add(current.tweetId);

            // Add previous tweet of the same user
            if (current.prev != null) {
                pq.offer(current.prev);
            }
        }

        return feed;
    }

    // Follow a user
    public void follow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        following
            .computeIfAbsent(followerId, k -> new HashSet<>())
            .add(followeeId);
    }

    // Unfollow a user
    public void unfollow(int followerId, int followeeId) {

        if (followerId == followeeId) {
            return;
        }

        following
            .computeIfAbsent(followerId, k -> new HashSet<>())
            .remove(followeeId);
    }
}
