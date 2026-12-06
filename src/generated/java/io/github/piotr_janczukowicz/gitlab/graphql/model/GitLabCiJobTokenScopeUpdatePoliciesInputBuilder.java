package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobTokenScopeUpdatePoliciesInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String targetPath;
    private Boolean defaultPermissions;
    private List<GitLabCiJobTokenScopePolicies> jobTokenPolicies;

    private GitLabCiJobTokenScopeUpdatePoliciesInputBuilder() {}

    public static GitLabCiJobTokenScopeUpdatePoliciesInputBuilder builder() {
        return new GitLabCiJobTokenScopeUpdatePoliciesInputBuilder();
    }

    public static GitLabCiJobTokenScopeUpdatePoliciesInputBuilder builder(final GitLabCiJobTokenScopeUpdatePoliciesInput from) {
        return new GitLabCiJobTokenScopeUpdatePoliciesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .targetPath(from.targetPath())
                .defaultPermissions(from.defaultPermissions())
                .jobTokenPolicies(from.jobTokenPolicies());
    }

    public GitLabCiJobTokenScopeUpdatePoliciesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiJobTokenScopeUpdatePoliciesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiJobTokenScopeUpdatePoliciesInputBuilder targetPath(final String targetPath) {
        this.targetPath = targetPath;
        return this;
    }

    public GitLabCiJobTokenScopeUpdatePoliciesInputBuilder defaultPermissions(final Boolean defaultPermissions) {
        this.defaultPermissions = defaultPermissions;
        return this;
    }

    public GitLabCiJobTokenScopeUpdatePoliciesInputBuilder jobTokenPolicies(final List<GitLabCiJobTokenScopePolicies> jobTokenPolicies) {
        this.jobTokenPolicies = jobTokenPolicies;
        return this;
    }

    public GitLabCiJobTokenScopeUpdatePoliciesInput build() {
        return new GitLabCiJobTokenScopeUpdatePoliciesInput(clientMutationId, projectPath, targetPath, defaultPermissions, jobTokenPolicies);
    }
}
