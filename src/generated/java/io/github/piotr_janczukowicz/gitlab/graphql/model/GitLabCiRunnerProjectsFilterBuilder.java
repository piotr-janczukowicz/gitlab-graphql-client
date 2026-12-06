package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiRunnerProjectsFilterBuilder {

    private Boolean membership;
    private String search;
    private Boolean searchNamespaces;
    private List<String> topics;
    private Boolean personal;
    private String sort;
    private String namespacePath;

    private GitLabCiRunnerProjectsFilterBuilder() {}

    public static GitLabCiRunnerProjectsFilterBuilder builder() {
        return new GitLabCiRunnerProjectsFilterBuilder();
    }

    public static GitLabCiRunnerProjectsFilterBuilder builder(final GitLabCiRunnerProjectsFilter from) {
        return new GitLabCiRunnerProjectsFilterBuilder()
                .membership(from.membership())
                .search(from.search())
                .searchNamespaces(from.searchNamespaces())
                .topics(from.topics())
                .personal(from.personal())
                .sort(from.sort())
                .namespacePath(from.namespacePath());
    }

    public GitLabCiRunnerProjectsFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabCiRunnerProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabCiRunnerProjectsFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabCiRunnerProjectsFilterBuilder topics(final List<String> topics) {
        this.topics = topics;
        return this;
    }

    public GitLabCiRunnerProjectsFilterBuilder personal(final Boolean personal) {
        this.personal = personal;
        return this;
    }

    public GitLabCiRunnerProjectsFilterBuilder sort(final String sort) {
        this.sort = sort;
        return this;
    }

    public GitLabCiRunnerProjectsFilterBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabCiRunnerProjectsFilter build() {
        return new GitLabCiRunnerProjectsFilter(membership, search, searchNamespaces, topics, personal, sort, namespacePath);
    }
}
