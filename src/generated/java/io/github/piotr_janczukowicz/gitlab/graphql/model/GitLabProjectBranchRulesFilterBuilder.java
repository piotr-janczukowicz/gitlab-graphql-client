package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectBranchRulesFilterBuilder {

    private Boolean buildMissing;

    private GitLabProjectBranchRulesFilterBuilder() {}

    public static GitLabProjectBranchRulesFilterBuilder builder() {
        return new GitLabProjectBranchRulesFilterBuilder();
    }

    public static GitLabProjectBranchRulesFilterBuilder builder(final GitLabProjectBranchRulesFilter from) {
        return new GitLabProjectBranchRulesFilterBuilder()
                .buildMissing(from.buildMissing());
    }

    public GitLabProjectBranchRulesFilterBuilder buildMissing(final Boolean buildMissing) {
        this.buildMissing = buildMissing;
        return this;
    }

    public GitLabProjectBranchRulesFilter build() {
        return new GitLabProjectBranchRulesFilter(buildMissing);
    }
}
