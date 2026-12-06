package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemDecisionResolutionInputBuilder {

    private String decision;
    private String rationale;
    private String resolvedById;

    private GitLabWorkItemDecisionResolutionInputBuilder() {}

    public static GitLabWorkItemDecisionResolutionInputBuilder builder() {
        return new GitLabWorkItemDecisionResolutionInputBuilder();
    }

    public static GitLabWorkItemDecisionResolutionInputBuilder builder(final GitLabWorkItemDecisionResolutionInput from) {
        return new GitLabWorkItemDecisionResolutionInputBuilder()
                .decision(from.decision())
                .rationale(from.rationale())
                .resolvedById(from.resolvedById());
    }

    public GitLabWorkItemDecisionResolutionInputBuilder decision(final String decision) {
        this.decision = decision;
        return this;
    }

    public GitLabWorkItemDecisionResolutionInputBuilder rationale(final String rationale) {
        this.rationale = rationale;
        return this;
    }

    public GitLabWorkItemDecisionResolutionInputBuilder resolvedById(final String resolvedById) {
        this.resolvedById = resolvedById;
        return this;
    }

    public GitLabWorkItemDecisionResolutionInput build() {
        return new GitLabWorkItemDecisionResolutionInput(decision, rationale, resolvedById);
    }
}
