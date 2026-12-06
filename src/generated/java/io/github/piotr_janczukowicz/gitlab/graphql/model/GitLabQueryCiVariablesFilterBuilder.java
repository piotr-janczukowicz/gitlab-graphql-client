package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryCiVariablesFilterBuilder {

    private GitLabCiVariableSort sort;

    private GitLabQueryCiVariablesFilterBuilder() {}

    public static GitLabQueryCiVariablesFilterBuilder builder() {
        return new GitLabQueryCiVariablesFilterBuilder();
    }

    public static GitLabQueryCiVariablesFilterBuilder builder(final GitLabQueryCiVariablesFilter from) {
        return new GitLabQueryCiVariablesFilterBuilder()
                .sort(from.sort());
    }

    public GitLabQueryCiVariablesFilterBuilder sort(final GitLabCiVariableSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabQueryCiVariablesFilter build() {
        return new GitLabQueryCiVariablesFilter(sort);
    }
}
