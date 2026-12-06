package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabOrganizationGroupsFilterBuilder {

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

    private GitLabOrganizationGroupsFilterBuilder() {}

    public static GitLabOrganizationGroupsFilterBuilder builder() {
        return new GitLabOrganizationGroupsFilterBuilder();
    }

    public static GitLabOrganizationGroupsFilterBuilder builder(final GitLabOrganizationGroupsFilter from) {
        return new GitLabOrganizationGroupsFilterBuilder()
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

    public GitLabOrganizationGroupsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder not(final GitLabBaseGroupsResolverNegatedParams not) {
        this.not = not;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder ownedOnly(final Boolean ownedOnly) {
        this.ownedOnly = ownedOnly;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder parentPath(final String parentPath) {
        this.parentPath = parentPath;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder withKnowledgeGraphEnabled(final Boolean withKnowledgeGraphEnabled) {
        this.withKnowledgeGraphEnabled = withKnowledgeGraphEnabled;
        return this;
    }

    public GitLabOrganizationGroupsFilterBuilder withDuoAgentPlatformEnabled(final Boolean withDuoAgentPlatformEnabled) {
        this.withDuoAgentPlatformEnabled = withDuoAgentPlatformEnabled;
        return this;
    }

    public GitLabOrganizationGroupsFilter build() {
        return new GitLabOrganizationGroupsFilter(ids, not, topLevelOnly, ownedOnly, search, sort, parentPath, includeSubgroups, visibilityLevel, allAvailable, markedForDeletionOn, active, aimedForDeletion, withKnowledgeGraphEnabled, withDuoAgentPlatformEnabled);
    }
}
