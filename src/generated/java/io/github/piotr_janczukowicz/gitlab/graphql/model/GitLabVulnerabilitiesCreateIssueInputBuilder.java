package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabVulnerabilitiesCreateIssueInputBuilder {

    private String clientMutationId;
    private String project;
    private List<String> vulnerabilityIds;

    private GitLabVulnerabilitiesCreateIssueInputBuilder() {}

    public static GitLabVulnerabilitiesCreateIssueInputBuilder builder() {
        return new GitLabVulnerabilitiesCreateIssueInputBuilder();
    }

    public static GitLabVulnerabilitiesCreateIssueInputBuilder builder(final GitLabVulnerabilitiesCreateIssueInput from) {
        return new GitLabVulnerabilitiesCreateIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .project(from.project())
                .vulnerabilityIds(from.vulnerabilityIds());
    }

    public GitLabVulnerabilitiesCreateIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVulnerabilitiesCreateIssueInputBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabVulnerabilitiesCreateIssueInputBuilder vulnerabilityIds(final List<String> vulnerabilityIds) {
        this.vulnerabilityIds = vulnerabilityIds;
        return this;
    }

    public GitLabVulnerabilitiesCreateIssueInput build() {
        return new GitLabVulnerabilitiesCreateIssueInput(clientMutationId, project, vulnerabilityIds);
    }
}
