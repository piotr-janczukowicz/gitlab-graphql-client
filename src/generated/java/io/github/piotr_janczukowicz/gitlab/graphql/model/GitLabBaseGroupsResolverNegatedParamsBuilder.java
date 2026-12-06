package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBaseGroupsResolverNegatedParamsBuilder {

    private List<String> ids;

    private GitLabBaseGroupsResolverNegatedParamsBuilder() {}

    public static GitLabBaseGroupsResolverNegatedParamsBuilder builder() {
        return new GitLabBaseGroupsResolverNegatedParamsBuilder();
    }

    public static GitLabBaseGroupsResolverNegatedParamsBuilder builder(final GitLabBaseGroupsResolverNegatedParams from) {
        return new GitLabBaseGroupsResolverNegatedParamsBuilder()
                .ids(from.ids());
    }

    public GitLabBaseGroupsResolverNegatedParamsBuilder ids(final List<String> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabBaseGroupsResolverNegatedParams build() {
        return new GitLabBaseGroupsResolverNegatedParams(ids);
    }
}
