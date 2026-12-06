package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectInheritedCiVariablesFilterBuilder {

    private GitLabCiGroupVariablesSort sort;

    private GitLabProjectInheritedCiVariablesFilterBuilder() {}

    public static GitLabProjectInheritedCiVariablesFilterBuilder builder() {
        return new GitLabProjectInheritedCiVariablesFilterBuilder();
    }

    public static GitLabProjectInheritedCiVariablesFilterBuilder builder(final GitLabProjectInheritedCiVariablesFilter from) {
        return new GitLabProjectInheritedCiVariablesFilterBuilder()
                .sort(from.sort());
    }

    public GitLabProjectInheritedCiVariablesFilterBuilder sort(final GitLabCiGroupVariablesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectInheritedCiVariablesFilter build() {
        return new GitLabProjectInheritedCiVariablesFilter(sort);
    }
}
