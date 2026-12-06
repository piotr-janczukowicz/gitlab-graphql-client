package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectRunnersFilterBuilder {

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

    private GitLabProjectRunnersFilterBuilder() {}

    public static GitLabProjectRunnersFilterBuilder builder() {
        return new GitLabProjectRunnersFilterBuilder();
    }

    public static GitLabProjectRunnersFilterBuilder builder(final GitLabProjectRunnersFilter from) {
        return new GitLabProjectRunnersFilterBuilder()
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
                .ownerFullPath(from.ownerFullPath());
    }

    public GitLabProjectRunnersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder status(final GitLabCiRunnerStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder type(final GitLabCiRunnerType type) {
        this.type = type;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder sort(final GitLabCiRunnerSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder upgradeStatus(final GitLabCiRunnerUpgradeStatus upgradeStatus) {
        this.upgradeStatus = upgradeStatus;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder creatorId(final String creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder creatorUsername(final String creatorUsername) {
        this.creatorUsername = creatorUsername;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabProjectRunnersFilterBuilder ownerFullPath(final String ownerFullPath) {
        this.ownerFullPath = ownerFullPath;
        return this;
    }

    public GitLabProjectRunnersFilter build() {
        return new GitLabProjectRunnersFilter(active, paused, status, type, tagList, search, sort, upgradeStatus, creatorId, creatorUsername, versionPrefix, ownerFullPath);
    }
}
