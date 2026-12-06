package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabQueryRunnersFilterBuilder {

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

    private GitLabQueryRunnersFilterBuilder() {}

    public static GitLabQueryRunnersFilterBuilder builder() {
        return new GitLabQueryRunnersFilterBuilder();
    }

    public static GitLabQueryRunnersFilterBuilder builder(final GitLabQueryRunnersFilter from) {
        return new GitLabQueryRunnersFilterBuilder()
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

    public GitLabQueryRunnersFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder status(final GitLabCiRunnerStatus status) {
        this.status = status;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder type(final GitLabCiRunnerType type) {
        this.type = type;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder sort(final GitLabCiRunnerSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder upgradeStatus(final GitLabCiRunnerUpgradeStatus upgradeStatus) {
        this.upgradeStatus = upgradeStatus;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder creatorId(final String creatorId) {
        this.creatorId = creatorId;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder creatorUsername(final String creatorUsername) {
        this.creatorUsername = creatorUsername;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder versionPrefix(final String versionPrefix) {
        this.versionPrefix = versionPrefix;
        return this;
    }

    public GitLabQueryRunnersFilterBuilder ownerFullPath(final String ownerFullPath) {
        this.ownerFullPath = ownerFullPath;
        return this;
    }

    public GitLabQueryRunnersFilter build() {
        return new GitLabQueryRunnersFilter(active, paused, status, type, tagList, search, sort, upgradeStatus, creatorId, creatorUsername, versionPrefix, ownerFullPath);
    }
}
