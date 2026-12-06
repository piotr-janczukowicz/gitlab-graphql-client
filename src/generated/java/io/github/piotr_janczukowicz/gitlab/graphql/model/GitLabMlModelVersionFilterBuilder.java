package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMlModelVersionFilterBuilder {

    private String modelVersionId;

    private GitLabMlModelVersionFilterBuilder() {}

    public static GitLabMlModelVersionFilterBuilder builder() {
        return new GitLabMlModelVersionFilterBuilder();
    }

    public static GitLabMlModelVersionFilterBuilder builder(final GitLabMlModelVersionFilter from) {
        return new GitLabMlModelVersionFilterBuilder()
                .modelVersionId(from.modelVersionId());
    }

    public GitLabMlModelVersionFilterBuilder modelVersionId(final String modelVersionId) {
        this.modelVersionId = modelVersionId;
        return this;
    }

    public GitLabMlModelVersionFilter build() {
        return new GitLabMlModelVersionFilter(modelVersionId);
    }
}
