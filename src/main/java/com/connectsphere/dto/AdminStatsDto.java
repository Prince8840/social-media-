package com.connectsphere.dto;

public class AdminStatsDto {
    private long totalUsers;
    private long totalPosts;
    private long totalComments;
    private long totalLikes;
    private long totalMessages;
    private long activeUsersToday;

    public AdminStatsDto() {
    }

    public AdminStatsDto(long totalUsers, long totalPosts, long totalComments, long totalLikes, long totalMessages, long activeUsersToday) {
        this.totalUsers = totalUsers;
        this.totalPosts = totalPosts;
        this.totalComments = totalComments;
        this.totalLikes = totalLikes;
        this.totalMessages = totalMessages;
        this.activeUsersToday = activeUsersToday;
    }

    public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }

    public long getTotalPosts() { return totalPosts; }
    public void setTotalPosts(long totalPosts) { this.totalPosts = totalPosts; }

    public long getTotalComments() { return totalComments; }
    public void setTotalComments(long totalComments) { this.totalComments = totalComments; }

    public long getTotalLikes() { return totalLikes; }
    public void setTotalLikes(long totalLikes) { this.totalLikes = totalLikes; }

    public long getTotalMessages() { return totalMessages; }
    public void setTotalMessages(long totalMessages) { this.totalMessages = totalMessages; }

    public long getActiveUsersToday() { return activeUsersToday; }
    public void setActiveUsersToday(long activeUsersToday) { this.activeUsersToday = activeUsersToday; }

    public static AdminStatsDtoBuilder builder() {
        return new AdminStatsDtoBuilder();
    }

    public static class AdminStatsDtoBuilder {
        private long totalUsers;
        private long totalPosts;
        private long totalComments;
        private long totalLikes;
        private long totalMessages;
        private long activeUsersToday;

        public AdminStatsDtoBuilder totalUsers(long totalUsers) { this.totalUsers = totalUsers; return this; }
        public AdminStatsDtoBuilder totalPosts(long totalPosts) { this.totalPosts = totalPosts; return this; }
        public AdminStatsDtoBuilder totalComments(long totalComments) { this.totalComments = totalComments; return this; }
        public AdminStatsDtoBuilder totalLikes(long totalLikes) { this.totalLikes = totalLikes; return this; }
        public AdminStatsDtoBuilder totalMessages(long totalMessages) { this.totalMessages = totalMessages; return this; }
        public AdminStatsDtoBuilder activeUsersToday(long activeUsersToday) { this.activeUsersToday = activeUsersToday; return this; }

        public AdminStatsDto build() {
            return new AdminStatsDto(totalUsers, totalPosts, totalComments, totalLikes, totalMessages, activeUsersToday);
        }
    }
}
