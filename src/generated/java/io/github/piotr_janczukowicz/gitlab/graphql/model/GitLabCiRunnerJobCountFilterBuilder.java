package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiRunnerJobCountFilterBuilder {

    private List<GitLabCiJobStatus> statuses;

    private GitLabCiRunnerJobCountFilterBuilder() {}

    public static GitLabCiRunnerJobCountFilterBuilder builder() {
        return new GitLabCiRunnerJobCountFilterBuilder();
    }

    public static GitLabCiRunnerJobCountFilterBuilder builder(final GitLabCiRunnerJobCountFilter from) {
        return new GitLabCiRunnerJobCountFilterBuilder()
                .statuses(from.statuses());
    }

    public GitLabCiRunnerJobCountFilterBuilder statuses(final List<GitLabCiJobStatus> statuses) {
        this.statuses = statuses;
        return this;
    }

    public GitLabCiRunnerJobCountFilter build() {
        return new GitLabCiRunnerJobCountFilter(statuses);
    }
}
