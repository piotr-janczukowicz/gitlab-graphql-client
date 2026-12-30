package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabOrganizationProjectsFilterBuilder {

    private Boolean membership;
    private String search;
    private Boolean searchNamespaces;
    private List<String> topics;
    private Boolean personal;
    private String sort;
    private String namespacePath;
    private List<String> ids;
    private List<String> fullPaths;
    private Boolean withIssuesEnabled;
    private Boolean withMergeRequestsEnabled;
    private GitLabProjectArchived archived;
    private GitLabAccessLevelEnum minAccessLevel;
    private String programmingLanguageName;
    private Boolean trending;
    private Boolean aimedForDeletion;
    private Boolean notAimedForDeletion;
    private LocalDate markedForDeletionOn;
    private Boolean active;
    private GitLabVisibilityLevelsEnum visibilityLevel;
    private Boolean lastRepositoryCheckFailed;
    private Boolean includeHidden;
    private GitLabDuoLicensedFeature duoLicensedFeature;
    private Boolean includeLinkedGroup;

    private GitLabOrganizationProjectsFilterBuilder() {}

    public static GitLabOrganizationProjectsFilterBuilder builder() {
        return new GitLabOrganizationProjectsFilterBuilder();
    }

    public static GitLabOrganizationProjectsFilterBuilder builder(final GitLabOrganizationProjectsFilter from) {
        return new GitLabOrganizationProjectsFilterBuilder()
                .membership(from.membership())
                .search(from.search())
                .searchNamespaces(from.searchNamespaces())
                .topics(from.topics())
                .personal(from.personal())
                .sort(from.sort())
                .namespacePath(from.namespacePath())
                .ids(from.ids())
                .fullPaths(from.fullPaths())
                .withIssuesEnabled(from.withIssuesEnabled())
                .withMergeRequestsEnabled(from.withMergeRequestsEnabled())
                .archived(from.archived())
                .minAccessLevel(from.minAccessLevel())
                .programmingLanguageName(from.programmingLanguageName())
                .trending(from.trending())
                .aimedForDeletion(from.aimedForDeletion())
                .notAimedForDeletion(from.notAimedForDeletion())
                .markedForDeletionOn(from.markedForDeletionOn())
                .active(from.active())
                .visibilityLevel(from.visibilityLevel())
                .lastRepositoryCheckFailed(from.lastRepositoryCheckFailed())
                .includeHidden(from.includeHidden())
                .duoLicensedFeature(from.duoLicensedFeature())
                .includeLinkedGroup(from.includeLinkedGroup());
    }

    public GitLabOrganizationProjectsFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder personal(final Boolean personal) {
        this.personal = personal;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder fullPaths(final List<String> fullPaths) {
        this.fullPaths = fullPaths;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder archived(final GitLabProjectArchived archived) {
        this.archived = archived;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder trending(final Boolean trending) {
        this.trending = trending;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder notAimedForDeletion(final Boolean notAimedForDeletion) {
        this.notAimedForDeletion = notAimedForDeletion;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder lastRepositoryCheckFailed(final Boolean lastRepositoryCheckFailed) {
        this.lastRepositoryCheckFailed = lastRepositoryCheckFailed;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder duoLicensedFeature(final GitLabDuoLicensedFeature duoLicensedFeature) {
        this.duoLicensedFeature = duoLicensedFeature;
        return this;
    }

    public GitLabOrganizationProjectsFilterBuilder includeLinkedGroup(final Boolean includeLinkedGroup) {
        this.includeLinkedGroup = includeLinkedGroup;
        return this;
    }

    public GitLabOrganizationProjectsFilter build() {
        return new GitLabOrganizationProjectsFilter(membership, search, searchNamespaces, topics, personal, sort, namespacePath, ids, fullPaths, withIssuesEnabled, withMergeRequestsEnabled, archived, minAccessLevel, programmingLanguageName, trending, aimedForDeletion, notAimedForDeletion, markedForDeletionOn, active, visibilityLevel, lastRepositoryCheckFailed, includeHidden, duoLicensedFeature, includeLinkedGroup);
    }
}
