package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabVulnerabilitiesSeverityOverrideInputBuilder {

    private String clientMutationId;
    private List<String> vulnerabilityIds;
    private GitLabVulnerabilitySeverity severity;
    private String comment;

    private GitLabVulnerabilitiesSeverityOverrideInputBuilder() {}

    public static GitLabVulnerabilitiesSeverityOverrideInputBuilder builder() {
        return new GitLabVulnerabilitiesSeverityOverrideInputBuilder();
    }

    public static GitLabVulnerabilitiesSeverityOverrideInputBuilder builder(final GitLabVulnerabilitiesSeverityOverrideInput from) {
        return new GitLabVulnerabilitiesSeverityOverrideInputBuilder()
                .clientMutationId(from.clientMutationId())
                .vulnerabilityIds(from.vulnerabilityIds())
                .severity(from.severity())
                .comment(from.comment());
    }

    public GitLabVulnerabilitiesSeverityOverrideInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabVulnerabilitiesSeverityOverrideInputBuilder vulnerabilityIds(final List<String> vulnerabilityIds) {
        this.vulnerabilityIds = vulnerabilityIds;
        return this;
    }

    public GitLabVulnerabilitiesSeverityOverrideInputBuilder severity(final GitLabVulnerabilitySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitLabVulnerabilitiesSeverityOverrideInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabVulnerabilitiesSeverityOverrideInput build() {
        return new GitLabVulnerabilitiesSeverityOverrideInput(clientMutationId, vulnerabilityIds, severity, comment);
    }
}
