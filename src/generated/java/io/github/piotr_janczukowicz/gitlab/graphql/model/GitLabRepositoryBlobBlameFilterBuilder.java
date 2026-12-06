package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryBlobBlameFilterBuilder {

    private Integer fromLine;
    private Boolean ignoreRevs;
    private Integer toLine;

    private GitLabRepositoryBlobBlameFilterBuilder() {}

    public static GitLabRepositoryBlobBlameFilterBuilder builder() {
        return new GitLabRepositoryBlobBlameFilterBuilder();
    }

    public static GitLabRepositoryBlobBlameFilterBuilder builder(final GitLabRepositoryBlobBlameFilter from) {
        return new GitLabRepositoryBlobBlameFilterBuilder()
                .fromLine(from.fromLine())
                .ignoreRevs(from.ignoreRevs())
                .toLine(from.toLine());
    }

    public GitLabRepositoryBlobBlameFilterBuilder fromLine(final Integer fromLine) {
        this.fromLine = fromLine;
        return this;
    }

    public GitLabRepositoryBlobBlameFilterBuilder ignoreRevs(final Boolean ignoreRevs) {
        this.ignoreRevs = ignoreRevs;
        return this;
    }

    public GitLabRepositoryBlobBlameFilterBuilder toLine(final Integer toLine) {
        this.toLine = toLine;
        return this;
    }

    public GitLabRepositoryBlobBlameFilter build() {
        return new GitLabRepositoryBlobBlameFilter(fromLine, ignoreRevs, toLine);
    }
}
