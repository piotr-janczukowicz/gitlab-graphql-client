package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupCiVariablesFilterBuilder {

    private GitLabCiVariableSort sort;

    private GitLabGroupCiVariablesFilterBuilder() {}

    public static GitLabGroupCiVariablesFilterBuilder builder() {
        return new GitLabGroupCiVariablesFilterBuilder();
    }

    public static GitLabGroupCiVariablesFilterBuilder builder(final GitLabGroupCiVariablesFilter from) {
        return new GitLabGroupCiVariablesFilterBuilder()
                .sort(from.sort());
    }

    public GitLabGroupCiVariablesFilterBuilder sort(final GitLabCiVariableSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupCiVariablesFilter build() {
        return new GitLabGroupCiVariablesFilter(sort);
    }
}
