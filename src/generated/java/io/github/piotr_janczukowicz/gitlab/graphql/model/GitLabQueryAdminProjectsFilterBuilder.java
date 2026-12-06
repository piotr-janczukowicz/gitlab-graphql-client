package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabQueryAdminProjectsFilterBuilder {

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

    private GitLabQueryAdminProjectsFilterBuilder() {}

    public static GitLabQueryAdminProjectsFilterBuilder builder() {
        return new GitLabQueryAdminProjectsFilterBuilder();
    }

    public static GitLabQueryAdminProjectsFilterBuilder builder(final GitLabQueryAdminProjectsFilter from) {
        return new GitLabQueryAdminProjectsFilterBuilder()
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
                .duoLicensedFeature(from.duoLicensedFeature());
    }

    public GitLabQueryAdminProjectsFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder personal(final Boolean personal) {
        this.personal = personal;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder fullPaths(final List<String> fullPaths) {
        this.fullPaths = fullPaths;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder archived(final GitLabProjectArchived archived) {
        this.archived = archived;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder trending(final Boolean trending) {
        this.trending = trending;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder notAimedForDeletion(final Boolean notAimedForDeletion) {
        this.notAimedForDeletion = notAimedForDeletion;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder lastRepositoryCheckFailed(final Boolean lastRepositoryCheckFailed) {
        this.lastRepositoryCheckFailed = lastRepositoryCheckFailed;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabQueryAdminProjectsFilterBuilder duoLicensedFeature(final GitLabDuoLicensedFeature duoLicensedFeature) {
        this.duoLicensedFeature = duoLicensedFeature;
        return this;
    }

    public GitLabQueryAdminProjectsFilter build() {
        return new GitLabQueryAdminProjectsFilter(membership, search, searchNamespaces, topics, personal, sort, namespacePath, ids, fullPaths, withIssuesEnabled, withMergeRequestsEnabled, archived, minAccessLevel, programmingLanguageName, trending, aimedForDeletion, notAimedForDeletion, markedForDeletionOn, active, visibilityLevel, lastRepositoryCheckFailed, includeHidden, duoLicensedFeature);
    }
}
