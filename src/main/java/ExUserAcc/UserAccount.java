package ExUserAcc;

public class UserAccount {
    private final String email;
    private final String userName;
    private final UserAccount[] followers;
    private final Post[] timeline;
    private final Post[] myPosts;
    private int followerCount;
    private int timelineCount;
    private int myPostCount;

    public UserAccount(String email, String userName) {
        this.email = email;
        this.userName = userName;
        this.followers = new UserAccount[100];
        this.timeline = new Post[10];
        this.myPosts = new Post[100];
        this.followerCount = 0;
        this.timelineCount = 0;
        this.myPostCount = 0;
    }

    public void publish(String quote) {
        Post newPost = new Post(this, quote);
        if (myPostCount < myPosts.length) {
            myPosts[myPostCount++] = newPost;
            updateTimeline(newPost);

            for (int i = 0; i < followerCount; i++) {
                followers[i].updateTimeline(newPost);
            }
        }
    }

    public boolean delete(int postIdx) {
        if (postIdx >= 0 && postIdx < myPostCount) {
            for (int i = postIdx; i < myPostCount - 1; i++) {
                myPosts[i] = myPosts[i + 1];
            }
            myPosts[myPostCount - 1] = null;
            myPostCount--;

            return true;
        }
        return false;
    }

    public String showTimeline() {
        StringBuilder result = new StringBuilder("Timeline de " + userName + ":\n");
        for (int i = 0; i < timelineCount; i++) {
            result.append(i).append(": ").append(timeline[i].show()).append("\n");
        }
        return result.toString();
    }

    public String showMyPosts() {
        StringBuilder result = new StringBuilder("Postagens de " + userName + ":\n");
        for (int i = 0; i < myPostCount; i++) {
            result.append(i).append(": ").append(myPosts[i].show()).append("\n");
        }
        return result.toString();
    }

    public String showMyFollowers() {
        StringBuilder result = new StringBuilder("Seguidores de " + userName + ":\n");
        for (int i = 0; i < followerCount; i++) {
            result.append("- ").append(followers[i].getUserName()).append("\n");
        }
        return result.toString();
    }

    public void clapPost(int postIdx) {
        if (postIdx >= 0 && postIdx < timelineCount) {
            timeline[postIdx].clap();
        }
    }

    public void booPost(int postIdx) {
        if (postIdx >= 0 && postIdx < timelineCount) {
            timeline[postIdx].boo();
        }
    }

    public void updateTimeline(Post newPost) {
        if (timelineCount < timeline.length) {
            timeline[timelineCount++] = newPost;
        } else {
            int oldestIndex = 0;
            for (int i = 1; i < timeline.length; i++) {
                if (timeline[i].getDate().isBefore(timeline[oldestIndex].getDate())) {
                    oldestIndex = i;
                }
            }
            timeline[oldestIndex] = newPost;
        }
    }

    public void acceptFollower(UserAccount newFollower) {
        if (!containsFollower(newFollower) && followerCount < followers.length) {
            followers[followerCount++] = newFollower;

            for (int i = 0; i < myPostCount; i++) {
                newFollower.updateTimeline(myPosts[i]);
            }
        }
    }

    private boolean containsFollower(UserAccount follower) {
        for (int i = 0; i < followerCount; i++) {
            if (followers[i] == follower) {
                return true;
            }
        }
        return false;
    }

    public void blockFollower(UserAccount follower) {
        int followerIndex = -1;

        for (int i = 0; i < followerCount; i++) {
            if (followers[i] == follower) {
                followerIndex = i;
                break;
            }
        }

        if (followerIndex != -1) {
            for (int i = followerIndex; i < followerCount - 1; i++) {
                followers[i] = followers[i + 1];
            }
            followers[followerCount - 1] = null;
            followerCount--;

        }
    }

    public String getEmail() {
        return email;
    }

    public String getUserName() {
        return userName;
    }
}