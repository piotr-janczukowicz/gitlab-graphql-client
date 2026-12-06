package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCiVariablesFilterBuilder {

    private GitLabCiVariableSort sort;

    private GitLabProjectCiVariablesFilterBuilder() {}

    public static GitLabProjectCiVariablesFilterBuilder builder() {
        return new GitLabProjectCiVariablesFilterBuilder();
    }

    public static GitLabProjectCiVariablesFilterBuilder builder(final GitLabProjectCiVariablesFilter from) {
        return new GitLabProjectCiVariablesFilterBuilder()
                .sort(from.sort());
    }

    public GitLabProjectCiVariablesFilterBuilder sort(final GitLabCiVariableSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectCiVariablesFilter build() {
        return new GitLabProjectCiVariablesFilter(sort);
    }
}
