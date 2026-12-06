package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectUpdateComplianceFrameworksInputBuilder {

    private String clientMutationId;
    private String projectId;
    private List<String> complianceFrameworkIds;

    private GitLabProjectUpdateComplianceFrameworksInputBuilder() {}

    public static GitLabProjectUpdateComplianceFrameworksInputBuilder builder() {
        return new GitLabProjectUpdateComplianceFrameworksInputBuilder();
    }

    public static GitLabProjectUpdateComplianceFrameworksInputBuilder builder(final GitLabProjectUpdateComplianceFrameworksInput from) {
        return new GitLabProjectUpdateComplianceFrameworksInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId())
                .complianceFrameworkIds(from.complianceFrameworkIds());
    }

    public GitLabProjectUpdateComplianceFrameworksInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabProjectUpdateComplianceFrameworksInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectUpdateComplianceFrameworksInputBuilder complianceFrameworkIds(final List<String> complianceFrameworkIds) {
        this.complianceFrameworkIds = complianceFrameworkIds;
        return this;
    }

    public GitLabProjectUpdateComplianceFrameworksInput build() {
        return new GitLabProjectUpdateComplianceFrameworksInput(clientMutationId, projectId, complianceFrameworkIds);
    }
}
