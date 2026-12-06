package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCurrentUserRunnersFilterBuilder {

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
    private String assignableToProjectPath;

    private GitLabCurrentUserRunnersFilterBuilder() {}

    public static GitLabCurrentUserRunnersFilterBuilder builder() {
        return new GitLabCurrentUserRunnersFilterBuilder();
    }

    public static GitLabCurrentUserRunnersFilterBuilder builder(final GitLabCurrentUserRunnersFilter from) {
        return new GitLabCurrentUserRunnersFilterBuilder()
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
                .assignableToProjectPath(from.assignableToProjectPath());
    }

    public GitLabCurrentUserRunnersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder status(final GitLabCiRunnerStatus status) {
        this.status = status;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder type(final GitLabCiRunnerType type) {
        this.type = type;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder sort(final GitLabCiRunnerSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder upgradeStatus(final GitLabCiRunnerUpgradeStatus upgradeStatus) {
        this.upgradeStatus = upgradeStatus;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder creatorId(final String creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder creatorUsername(final String creatorUsername) {
        this.creatorUsername = creatorUsername;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder ownerFullPath(final String ownerFullPath) {
        this.ownerFullPath = ownerFullPath;
        return this;
    }

    public GitLabCurrentUserRunnersFilterBuilder assignableToProjectPath(final String assignableToProjectPath) {
        this.assignableToProjectPath = assignableToProjectPath;
        return this;
    }

    public GitLabCurrentUserRunnersFilter build() {
        return new GitLabCurrentUserRunnersFilter(active, paused, status, type, tagList, search, sort, upgradeStatus, creatorId, creatorUsername, versionPrefix, ownerFullPath, assignableToProjectPath);
    }
}
