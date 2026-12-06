package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabVulnerabilitiesDismissInputBuilder {

    private String clientMutationId;
    private List<String> vulnerabilityIds;
    private String comment;
    private GitLabVulnerabilityDismissalReason dismissalReason;

    private GitLabVulnerabilitiesDismissInputBuilder() {}

    public static GitLabVulnerabilitiesDismissInputBuilder builder() {
        return new GitLabVulnerabilitiesDismissInputBuilder();
    }

    public static GitLabVulnerabilitiesDismissInputBuilder builder(final GitLabVulnerabilitiesDismissInput from) {
        return new GitLabVulnerabilitiesDismissInputBuilder()
                .clientMutationId(from.clientMutationId())
                .vulnerabilityIds(from.vulnerabilityIds())
                .comment(from.comment())
                .dismissalReason(from.dismissalReason());
    }

    public GitLabVulnerabilitiesDismissInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVulnerabilitiesDismissInputBuilder vulnerabilityIds(final List<String> vulnerabilityIds) {
        this.vulnerabilityIds = vulnerabilityIds;
        return this;
    }

    public GitLabVulnerabilitiesDismissInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabVulnerabilitiesDismissInputBuilder dismissalReason(final GitLabVulnerabilityDismissalReason dismissalReason) {
        this.dismissalReason = dismissalReason;
        return this;
    }

    public GitLabVulnerabilitiesDismissInput build() {
        return new GitLabVulnerabilitiesDismissInput(clientMutationId, vulnerabilityIds, comment, dismissalReason);
    }
}
