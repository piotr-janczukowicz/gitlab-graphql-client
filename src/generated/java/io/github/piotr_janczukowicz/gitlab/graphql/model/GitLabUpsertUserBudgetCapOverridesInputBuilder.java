package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUpsertUserBudgetCapOverridesInputBuilder {

    private String clientMutationId;
    private List<GitLabBudgetCapUserOverrideInput> overrides;
    private String namespacePath;
    private String organizationId;

    private GitLabUpsertUserBudgetCapOverridesInputBuilder() {}

    public static GitLabUpsertUserBudgetCapOverridesInputBuilder builder() {
        return new GitLabUpsertUserBudgetCapOverridesInputBuilder();
    }

    public static GitLabUpsertUserBudgetCapOverridesInputBuilder builder(final GitLabUpsertUserBudgetCapOverridesInput from) {
        return new GitLabUpsertUserBudgetCapOverridesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .overrides(from.overrides())
                .namespacePath(from.namespacePath())
                .organizationId(from.organizationId());
    }

    public GitLabUpsertUserBudgetCapOverridesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabUpsertUserBudgetCapOverridesInputBuilder overrides(final List<GitLabBudgetCapUserOverrideInput> overrides) {
        this.overrides = overrides;
        return this;
    }

    public GitLabUpsertUserBudgetCapOverridesInputBuilder namespacePath(final String namespacePath) {
        this.namespacePath = namespacePath;
        return this;
    }

    public GitLabUpsertUserBudgetCapOverridesInputBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabUpsertUserBudgetCapOverridesInput build() {
        return new GitLabUpsertUserBudgetCapOverridesInput(clientMutationId, overrides, namespacePath, organizationId);
    }
}
