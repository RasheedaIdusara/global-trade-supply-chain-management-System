package lk.globaltrade.dto;

public record UserStatsDTO(
        long totalUsers,
        long activeUsers,
        long inactiveUsers
) {
}
