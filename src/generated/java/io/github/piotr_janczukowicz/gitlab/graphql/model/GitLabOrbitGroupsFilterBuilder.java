package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabOrbitGroupsFilterBuilder {

    private List<String> ids;
    private GitLabBaseGroupsResolverNegatedParams not;
    private Boolean topLevelOnly;
    private Boolean ownedOnly;
    private String search;
    private String sort;
    private String parentPath;
    private Boolean includeSubgroups;
    private GitLabVisibilityLevelsEnum visibilityLevel;
    private Boolean allAvailable;
    private LocalDate markedForDeletionOn;
    private Boolean active;
    private Boolean aimedForDeletion;
    private Boolean enabled;

    private GitLabOrbitGroupsFilterBuilder() {}

    public static GitLabOrbitGroupsFilterBuilder builder() {
        return new GitLabOrbitGroupsFilterBuilder();
    }

    public static GitLabOrbitGroupsFilterBuilder builder(final GitLabOrbitGroupsFilter from) {
        return new GitLabOrbitGroupsFilterBuilder()
                .ids(from.ids())
                .not(from.not())
                .topLevelOnly(from.topLevelOnly())
                .ownedOnly(from.ownedOnly())
                .search(from.search())
                .sort(from.sort())
                .parentPath(from.parentPath())
                .includeSubgroups(from.includeSubgroups())
                .visibilityLevel(from.visibilityLevel())
                .allAvailable(from.allAvailable())
                .markedForDeletionOn(from.markedForDeletionOn())
                .active(from.active())
                .aimedForDeletion(from.aimedForDeletion())
                .enabled(from.enabled());
    }

    public GitLabOrbitGroupsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder not(final GitLabBaseGroupsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder ownedOnly(final Boolean ownedOnly) {
        this.ownedOnly = ownedOnly;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder parentPath(final String parentPath) {
        this.parentPath = parentPath;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabOrbitGroupsFilterBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitLabOrbitGroupsFilter build() {
        return new GitLabOrbitGroupsFilter(ids, not, topLevelOnly, ownedOnly, search, sort, parentPath, includeSubgroups, visibilityLevel, allAvailable, markedForDeletionOn, active, aimedForDeletion, enabled);
    }
}
