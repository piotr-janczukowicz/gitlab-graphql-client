package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDismissPolicyViolationsInputBuilder {

    private String clientMutationId;
    private String projectPath;
    private String iid;
    private List<String> securityPolicyIds;
    private List<GitLabDismissalType> dismissalTypes;
    private String comment;

    private GitLabDismissPolicyViolationsInputBuilder() {}

    public static GitLabDismissPolicyViolationsInputBuilder builder() {
        return new GitLabDismissPolicyViolationsInputBuilder();
    }

    public static GitLabDismissPolicyViolationsInputBuilder builder(final GitLabDismissPolicyViolationsInput from) {
        return new GitLabDismissPolicyViolationsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectPath(from.projectPath())
                .iid(from.iid())
                .securityPolicyIds(from.securityPolicyIds())
                .dismissalTypes(from.dismissalTypes())
                .comment(from.comment());
    }

    public GitLabDismissPolicyViolationsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabDismissPolicyViolationsInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabDismissPolicyViolationsInputBuilder iid(final String iid) {
        this.iid = iid;
        return this;
    }

    public GitLabDismissPolicyViolationsInputBuilder securityPolicyIds(final List<String> securityPolicyIds) {
        this.securityPolicyIds = securityPolicyIds;
        return this;
    }

    public GitLabDismissPolicyViolationsInputBuilder dismissalTypes(final List<GitLabDismissalType> dismissalTypes) {
        this.dismissalTypes = dismissalTypes;
        return this;
    }

    public GitLabDismissPolicyViolationsInputBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabDismissPolicyViolationsInput build() {
        return new GitLabDismissPolicyViolationsInput(clientMutationId, projectPath, iid, securityPolicyIds, dismissalTypes, comment);
    }
}
