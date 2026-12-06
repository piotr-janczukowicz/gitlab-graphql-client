package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApproveDeploymentInputBuilder {

    private String clientMutationId;
    private String id;
    private GitLabDeploymentsApprovalStatus status;
    private String comment;
    private String representedAs;

    private GitLabApproveDeploymentInputBuilder() {}

    public static GitLabApproveDeploymentInputBuilder builder() {
        return new GitLabApproveDeploymentInputBuilder();
    }

    public static GitLabApproveDeploymentInputBuilder builder(final GitLabApproveDeploymentInput from) {
        return new GitLabApproveDeploymentInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .status(from.status())
                .comment(from.comment())
                .representedAs(from.representedAs());
    }

    public GitLabApproveDeploymentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabApproveDeploymentInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabApproveDeploymentInputBuilder status(final GitLabDeploymentsApprovalStatus status) {
        this.status = status;
        return this;
    }

    public GitLabApproveDeploymentInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabApproveDeploymentInputBuilder representedAs(final String representedAs) {
        this.representedAs = representedAs;
        return this;
    }

    public GitLabApproveDeploymentInput build() {
        return new GitLabApproveDeploymentInput(clientMutationId, id, status, comment, representedAs);
    }
}
