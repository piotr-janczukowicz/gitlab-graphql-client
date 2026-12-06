package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabJiraUserSelector {

    @Nullable Integer gitlabId();

    @Nullable String gitlabName();

    @Nullable String gitlabUsername();

    String jiraAccountId();

    String jiraDisplayName();

    @Nullable String jiraEmail();
}
