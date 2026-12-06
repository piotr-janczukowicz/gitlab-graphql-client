package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabRepositoryCommitsFilterBuilder {

    private String path;
    private String query;
    private String author;
    private Instant committedBefore;
    private Instant committedAfter;
    private Boolean firstParent;
    private GitLabCommitOrder order;

    private GitLabRepositoryCommitsFilterBuilder() {}

    public static GitLabRepositoryCommitsFilterBuilder builder() {
        return new GitLabRepositoryCommitsFilterBuilder();
    }

    public static GitLabRepositoryCommitsFilterBuilder builder(final GitLabRepositoryCommitsFilter from) {
        return new GitLabRepositoryCommitsFilterBuilder()
                .path(from.path())
                .query(from.query())
                .author(from.author())
                .committedBefore(from.committedBefore())
                .committedAfter(from.committedAfter())
                .firstParent(from.firstParent())
                .order(from.order());
    }

    public GitLabRepositoryCommitsFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabRepositoryCommitsFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabRepositoryCommitsFilterBuilder author(final String author) {
        this.author = author;
        return this;
    }

    public GitLabRepositoryCommitsFilterBuilder committedBefore(final Instant committedBefore) {
        this.committedBefore = committedBefore;
        return this;
    }

    public GitLabRepositoryCommitsFilterBuilder committedAfter(final Instant committedAfter) {
        this.committedAfter = committedAfter;
        return this;
    }

    public GitLabRepositoryCommitsFilterBuilder firstParent(final Boolean firstParent) {
        this.firstParent = firstParent;
        return this;
    }

    public GitLabRepositoryCommitsFilterBuilder order(final GitLabCommitOrder order) {
        this.order = order;
        return this;
    }

    public GitLabRepositoryCommitsFilter build() {
        return new GitLabRepositoryCommitsFilter(path, query, author, committedBefore, committedAfter, firstParent, order);
    }
}
