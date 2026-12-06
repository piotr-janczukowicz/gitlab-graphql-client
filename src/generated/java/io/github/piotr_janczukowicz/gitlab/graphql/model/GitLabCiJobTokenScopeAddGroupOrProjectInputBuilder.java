package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String targetPath;
    private Boolean defaultPermissions;
    private List<GitLabCiJobTokenScopePolicies> jobTokenPolicies;

    private GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder() {}

    public static GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder builder() {
        return new GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder();
    }

    public static GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder builder(final GitLabCiJobTokenScopeAddGroupOrProjectInput from) {
        return new GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .targetPath(from.targetPath())
                .defaultPermissions(from.defaultPermissions())
                .jobTokenPolicies(from.jobTokenPolicies());
    }

    public GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder targetPath(final String targetPath) {
        this.targetPath = targetPath;
        return this;
    }

    public GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder defaultPermissions(final Boolean defaultPermissions) {
        this.defaultPermissions = defaultPermissions;
        return this;
    }

    public GitLabCiJobTokenScopeAddGroupOrProjectInputBuilder jobTokenPolicies(final List<GitLabCiJobTokenScopePolicies> jobTokenPolicies) {
        this.jobTokenPolicies = jobTokenPolicies;
        return this;
    }

    public GitLabCiJobTokenScopeAddGroupOrProjectInput build() {
        return new GitLabCiJobTokenScopeAddGroupOrProjectInput(clientMutationId, projectPath, targetPath, defaultPermissions, jobTokenPolicies);
    }
}
