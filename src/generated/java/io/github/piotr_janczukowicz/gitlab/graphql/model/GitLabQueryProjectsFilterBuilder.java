package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabQueryProjectsFilterBuilder {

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

    private GitLabQueryProjectsFilterBuilder() {}

    public static GitLabQueryProjectsFilterBuilder builder() {
        return new GitLabQueryProjectsFilterBuilder();
    }

    public static GitLabQueryProjectsFilterBuilder builder(final GitLabQueryProjectsFilter from) {
        return new GitLabQueryProjectsFilterBuilder()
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

    public GitLabQueryProjectsFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder personal(final Boolean personal) {
        this.personal = personal;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder fullPaths(final List<String> fullPaths) {
        this.fullPaths = fullPaths;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder archived(final GitLabProjectArchived archived) {
        this.archived = archived;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder minAccessLevel(final GitLabAccessLevelEnum minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder programmingLanguageName(final String programmingLanguageName) {
        this.programmingLanguageName = programmingLanguageName;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder trending(final Boolean trending) {
        this.trending = trending;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder aimedForDeletion(final Boolean aimedForDeletion) {
        this.aimedForDeletion = aimedForDeletion;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder notAimedForDeletion(final Boolean notAimedForDeletion) {
        this.notAimedForDeletion = notAimedForDeletion;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder visibilityLevel(final GitLabVisibilityLevelsEnum visibilityLevel) {
        this.visibilityLevel = visibilityLevel;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder lastRepositoryCheckFailed(final Boolean lastRepositoryCheckFailed) {
        this.lastRepositoryCheckFailed = lastRepositoryCheckFailed;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabQueryProjectsFilterBuilder duoLicensedFeature(final GitLabDuoLicensedFeature duoLicensedFeature) {
        this.duoLicensedFeature = duoLicensedFeature;
        return this;
    }

    public GitLabQueryProjectsFilter build() {
        return new GitLabQueryProjectsFilter(membership, search, searchNamespaces, topics, personal, sort, namespacePath, ids, fullPaths, withIssuesEnabled, withMergeRequestsEnabled, archived, minAccessLevel, programmingLanguageName, trending, aimedForDeletion, notAimedForDeletion, markedForDeletionOn, active, visibilityLevel, lastRepositoryCheckFailed, includeHidden, duoLicensedFeature);
    }
}
