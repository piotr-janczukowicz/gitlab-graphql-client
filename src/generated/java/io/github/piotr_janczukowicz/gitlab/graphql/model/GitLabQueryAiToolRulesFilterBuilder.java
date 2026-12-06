package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiToolRulesFilterBuilder {

    private String projectPath;
    private String search;
    private GitLabAiToolActionType actionType;
    private GitLabAiToolSource source;

    private GitLabQueryAiToolRulesFilterBuilder() {}

    public static GitLabQueryAiToolRulesFilterBuilder builder() {
        return new GitLabQueryAiToolRulesFilterBuilder();
    }

    public static GitLabQueryAiToolRulesFilterBuilder builder(final GitLabQueryAiToolRulesFilter from) {
        return new GitLabQueryAiToolRulesFilterBuilder()
                .projectPath(from.projectPath())
                .search(from.search())
                .actionType(from.actionType())
                .source(from.source());
    }

    public GitLabQueryAiToolRulesFilterBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabQueryAiToolRulesFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabQueryAiToolRulesFilterBuilder actionType(final GitLabAiToolActionType actionType) {
        this.actionType = actionType;
        return this;
    }

    public GitLabQueryAiToolRulesFilterBuilder source(final GitLabAiToolSource source) {
        this.source = source;
        return this;
    }

    public GitLabQueryAiToolRulesFilter build() {
        return new GitLabQueryAiToolRulesFilter(projectPath, search, actionType, source);
    }
}
