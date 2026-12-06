package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabBulkUpdateAiToolRulesInputBuilder {

    private String clientMutationId;
    private String fullPath;
    private String projectPath;
    private List<GitLabBulkToolRuleInput> toolRules;

    private GitLabBulkUpdateAiToolRulesInputBuilder() {}

    public static GitLabBulkUpdateAiToolRulesInputBuilder builder() {
        return new GitLabBulkUpdateAiToolRulesInputBuilder();
    }

    public static GitLabBulkUpdateAiToolRulesInputBuilder builder(final GitLabBulkUpdateAiToolRulesInput from) {
        return new GitLabBulkUpdateAiToolRulesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fullPath(from.fullPath())
                .projectPath(from.projectPath())
                .toolRules(from.toolRules());
    }

    public GitLabBulkUpdateAiToolRulesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitLabBulkUpdateAiToolRulesInputBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabBulkUpdateAiToolRulesInputBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabBulkUpdateAiToolRulesInputBuilder toolRules(final List<GitLabBulkToolRuleInput> toolRules) {
        this.toolRules = toolRules;
        return this;
    }

    public GitLabBulkUpdateAiToolRulesInput build() {
        return new GitLabBulkUpdateAiToolRulesInput(clientMutationId, fullPath, projectPath, toolRules);
    }
}
