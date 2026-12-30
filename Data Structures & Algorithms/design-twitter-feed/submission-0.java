class Twitter {

    private int time;

    private Map<Integer, List<int[]>> tweets;
    private Map<Integer, Set<Integer>> following;

    public Twitter() {
        time = 0;
        tweets = new HashMap<>();
        following = new HashMap<>();
    }

    public void postTweet(int userId, int tweetId) {
        tweets.putIfAbsent(userId, new ArrayList<>());

        tweets.get(userId).add(new int[]{time++, tweetId});
    }

    public List<Integer> getNewsFeed(int userId) {

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> b[0] - a[0]
        );

        Set<Integer> users = new HashSet<>();

        users.add(userId);

        if (following.containsKey(userId)) {
            users.addAll(following.get(userId));
        }

        for (int user : users) {

            if (tweets.containsKey(user)) {

                for (int[] tweet : tweets.get(user)) {
                    pq.offer(tweet);
                }
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!pq.isEmpty() && result.size() < 10) {
            result.add(pq.poll()[1]);
        }

        return result;
    }

    public void follow(int followerId, int followeeId) {

        if (followerId == followeeId) return;

        following.putIfAbsent(followerId, new HashSet<>());

        following.get(followerId).add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {

        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}