package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityFindingSeverityOverrideInputBuilder {

    private String clientMutationId;
    private String uuid;
    private GitLabVulnerabilitySeverity severity;

    private GitLabSecurityFindingSeverityOverrideInputBuilder() {}

    public static GitLabSecurityFindingSeverityOverrideInputBuilder builder() {
        return new GitLabSecurityFindingSeverityOverrideInputBuilder();
    }

    public static GitLabSecurityFindingSeverityOverrideInputBuilder builder(final GitLabSecurityFindingSeverityOverrideInput from) {
        return new GitLabSecurityFindingSeverityOverrideInputBuilder()
                .clientMutationId(from.clientMutationId())
                .uuid(from.uuid())
                .severity(from.severity());
    }

    public GitLabSecurityFindingSeverityOverrideInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabSecurityFindingSeverityOverrideInputBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitLabSecurityFindingSeverityOverrideInputBuilder severity(final GitLabVulnerabilitySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabSecurityFindingSeverityOverrideInput build() {
        return new GitLabSecurityFindingSeverityOverrideInput(clientMutationId, uuid, severity);
    }
}
