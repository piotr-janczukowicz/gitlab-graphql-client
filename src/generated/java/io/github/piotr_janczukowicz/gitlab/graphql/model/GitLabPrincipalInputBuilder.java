package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabPrincipalInputBuilder {

    private Integer id;
    private GitLabPrincipalType type;

    private GitLabPrincipalInputBuilder() {}

    public static GitLabPrincipalInputBuilder builder() {
        return new GitLabPrincipalInputBuilder();
    }

    public static GitLabPrincipalInputBuilder builder(final GitLabPrincipalInput from) {
        return new GitLabPrincipalInputBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitLabPrincipalInputBuilder id(final Integer id) {
        this.id = id;
        return this;
    }

    public GitLabPrincipalInputBuilder type(final GitLabPrincipalType type) {
        this.type = type;
        return this;
    }

    public GitLabPrincipalInput build() {
        return new GitLabPrincipalInput(id, type);
    }
}
