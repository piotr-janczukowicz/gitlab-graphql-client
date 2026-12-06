package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupRunnersFilterBuilder {

    private Boolean active;
    private Boolean paused;
    private GitLabCiRunnerStatus status;
    private GitLabCiRunnerType type;
    private List<String> tagList;
    private String search;
    private GitLabCiRunnerSort sort;
    private GitLabCiRunnerUpgradeStatus upgradeStatus;
    private String creatorId;
    private String creatorUsername;
    private String versionPrefix;
    private String ownerFullPath;
    private GitLabCiRunnerMembershipFilter membership;

    private GitLabGroupRunnersFilterBuilder() {}

    public static GitLabGroupRunnersFilterBuilder builder() {
        return new GitLabGroupRunnersFilterBuilder();
    }

    public static GitLabGroupRunnersFilterBuilder builder(final GitLabGroupRunnersFilter from) {
        return new GitLabGroupRunnersFilterBuilder()
                .active(from.active())
                .paused(from.paused())
                .status(from.status())
                .type(from.type())
                .tagList(from.tagList())
                .search(from.search())
                .sort(from.sort())
                .upgradeStatus(from.upgradeStatus())
                .creatorId(from.creatorId())
                .creatorUsername(from.creatorUsername())
                .versionPrefix(from.versionPrefix())
                .ownerFullPath(from.ownerFullPath())
                .membership(from.membership());
    }

    public GitLabGroupRunnersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder status(final GitLabCiRunnerStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder type(final GitLabCiRunnerType type) {
        this.type = type;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder sort(final GitLabCiRunnerSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder upgradeStatus(final GitLabCiRunnerUpgradeStatus upgradeStatus) {
        this.upgradeStatus = upgradeStatus;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder creatorId(final String creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder creatorUsername(final String creatorUsername) {
        this.creatorUsername = creatorUsername;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder ownerFullPath(final String ownerFullPath) {
        this.ownerFullPath = ownerFullPath;
        return this;
    }

    public GitLabGroupRunnersFilterBuilder membership(final GitLabCiRunnerMembershipFilter membership) {
        this.membership = membership;
        return this;
    }

    public GitLabGroupRunnersFilter build() {
        return new GitLabGroupRunnersFilter(active, paused, status, type, tagList, search, sort, upgradeStatus, creatorId, creatorUsername, versionPrefix, ownerFullPath, membership);
    }
}
