package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabQueryGroupsFilterBuilder {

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
    private Boolean withKnowledgeGraphEnabled;
    private Boolean withDuoAgentPlatformEnabled;

    private GitLabQueryGroupsFilterBuilder() {}

    public static GitLabQueryGroupsFilterBuilder builder() {
        return new GitLabQueryGroupsFilterBuilder();
    }

    public static GitLabQueryGroupsFilterBuilder builder(final GitLabQueryGroupsFilter from) {
        return new GitLabQueryGroupsFilterBuilder()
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
                .withKnowledgeGraphEnabled(from.withKnowledgeGraphEnabled())
                .withDuoAgentPlatformEnabled(from.withDuoAgentPlatformEnabled());
    }

    public GitLabQueryGroupsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder not(final GitLabBaseGroupsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder ownedOnly(final Boolean ownedOnly) {
        this.ownedOnly = ownedOnly;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder parentPath(final String parentPath) {
        this.parentPath = parentPath;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder withKnowledgeGraphEnabled(final Boolean withKnowledgeGraphEnabled) {
        this.withKnowledgeGraphEnabled = withKnowledgeGraphEnabled;
        return this;
    }

    public GitLabQueryGroupsFilterBuilder withDuoAgentPlatformEnabled(final Boolean withDuoAgentPlatformEnabled) {
        this.withDuoAgentPlatformEnabled = withDuoAgentPlatformEnabled;
        return this;
    }

    public GitLabQueryGroupsFilter build() {
        return new GitLabQueryGroupsFilter(ids, not, topLevelOnly, ownedOnly, search, sort, parentPath, includeSubgroups, visibilityLevel, allAvailable, markedForDeletionOn, active, aimedForDeletion, withKnowledgeGraphEnabled, withDuoAgentPlatformEnabled);
    }
}
