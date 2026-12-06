package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApprovalProjectRuleUpdateInputBuilder {

    private String clientMutationId;
    private String id;
    private String name;
    private Integer approvalsRequired;
    private List<String> userIds;
    private List<String> groupIds;
    private Double coverageMinimumThreshold;

    private GitLabApprovalProjectRuleUpdateInputBuilder() {}

    public static GitLabApprovalProjectRuleUpdateInputBuilder builder() {
        return new GitLabApprovalProjectRuleUpdateInputBuilder();
    }

    public static GitLabApprovalProjectRuleUpdateInputBuilder builder(final GitLabApprovalProjectRuleUpdateInput from) {
        return new GitLabApprovalProjectRuleUpdateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .id(from.id())
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .userIds(from.userIds())
                .groupIds(from.groupIds())
                .coverageMinimumThreshold(from.coverageMinimumThreshold());
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder userIds(final List<String> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder groupIds(final List<String> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInputBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabApprovalProjectRuleUpdateInput build() {
        return new GitLabApprovalProjectRuleUpdateInput(clientMutationId, id, name, approvalsRequired, userIds, groupIds, coverageMinimumThreshold);
    }
}
