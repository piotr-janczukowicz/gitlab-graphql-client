package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabQueryCiConfigFilterBuilder {

    private String sha;
    private Boolean dryRun;
    private Boolean skipVerifyProjectSha;

    private GitLabQueryCiConfigFilterBuilder() {}

    public static GitLabQueryCiConfigFilterBuilder builder() {
        return new GitLabQueryCiConfigFilterBuilder();
    }

    public static GitLabQueryCiConfigFilterBuilder builder(final GitLabQueryCiConfigFilter from) {
        return new GitLabQueryCiConfigFilterBuilder()
                .sha(from.sha())
                .dryRun(from.dryRun())
                .skipVerifyProjectSha(from.skipVerifyProjectSha());
    }

    public GitLabQueryCiConfigFilterBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabQueryCiConfigFilterBuilder dryRun(final Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }

    public GitLabQueryCiConfigFilterBuilder skipVerifyProjectSha(final Boolean skipVerifyProjectSha) {
        this.skipVerifyProjectSha = skipVerifyProjectSha;
        return this;
    }

    public GitLabQueryCiConfigFilter build() {
        return new GitLabQueryCiConfigFilter(sha, dryRun, skipVerifyProjectSha);
    }
}
