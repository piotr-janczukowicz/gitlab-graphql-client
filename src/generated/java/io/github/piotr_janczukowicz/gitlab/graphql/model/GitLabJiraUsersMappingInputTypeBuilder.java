package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabJiraUsersMappingInputTypeBuilder {

    private Integer gitlabId;
    private String jiraAccountId;

    private GitLabJiraUsersMappingInputTypeBuilder() {}

    public static GitLabJiraUsersMappingInputTypeBuilder builder() {
        return new GitLabJiraUsersMappingInputTypeBuilder();
    }

    public static GitLabJiraUsersMappingInputTypeBuilder builder(final GitLabJiraUsersMappingInputType from) {
        return new GitLabJiraUsersMappingInputTypeBuilder()
                .gitlabId(from.gitlabId())
                .jiraAccountId(from.jiraAccountId());
    }

    public GitLabJiraUsersMappingInputTypeBuilder gitlabId(final Integer gitlabId) {
        this.gitlabId = gitlabId;
        return this;
    }

    public GitLabJiraUsersMappingInputTypeBuilder jiraAccountId(final String jiraAccountId) {
        this.jiraAccountId = jiraAccountId;
        return this;
    }

    public GitLabJiraUsersMappingInputType build() {
        return new GitLabJiraUsersMappingInputType(gitlabId, jiraAccountId);
    }
}
