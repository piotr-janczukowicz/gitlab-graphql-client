package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryAiSelfHostedModelsFilterBuilder {

    private String id;

    private GitLabQueryAiSelfHostedModelsFilterBuilder() {}

    public static GitLabQueryAiSelfHostedModelsFilterBuilder builder() {
        return new GitLabQueryAiSelfHostedModelsFilterBuilder();
    }

    public static GitLabQueryAiSelfHostedModelsFilterBuilder builder(final GitLabQueryAiSelfHostedModelsFilter from) {
        return new GitLabQueryAiSelfHostedModelsFilterBuilder()
                .id(from.id());
    }

    public GitLabQueryAiSelfHostedModelsFilterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabQueryAiSelfHostedModelsFilter build() {
        return new GitLabQueryAiSelfHostedModelsFilter(id);
    }
}
