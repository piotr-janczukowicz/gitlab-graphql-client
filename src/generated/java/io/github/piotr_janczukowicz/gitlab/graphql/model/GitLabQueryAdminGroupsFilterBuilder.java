package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabQueryAdminGroupsFilterBuilder {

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

    private GitLabQueryAdminGroupsFilterBuilder() {}

    public static GitLabQueryAdminGroupsFilterBuilder builder() {
        return new GitLabQueryAdminGroupsFilterBuilder();
    }

    public static GitLabQueryAdminGroupsFilterBuilder builder(final GitLabQueryAdminGroupsFilter from) {
        return new GitLabQueryAdminGroupsFilterBuilder()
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
                .aimedForDeletion(from.aimedForDeletion());
    }

    public GitLabQueryAdminGroupsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder not(final GitLabBaseGroupsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder ownedOnly(final Boolean ownedOnly) {
        this.ownedOnly = ownedOnly;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder parentPath(final String parentPath) {
        this.parentPath = parentPath;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabQueryAdminGroupsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabQueryAdminGroupsFilter build() {
        return new GitLabQueryAdminGroupsFilter(ids, not, topLevelOnly, ownedOnly, search, sort, parentPath, includeSubgroups, visibilityLevel, allAvailable, markedForDeletionOn, active, aimedForDeletion);
    }
}
