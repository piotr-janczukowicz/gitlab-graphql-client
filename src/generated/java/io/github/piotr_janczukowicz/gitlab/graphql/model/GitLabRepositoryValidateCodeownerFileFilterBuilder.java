package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabRepositoryValidateCodeownerFileFilterBuilder {

    private String ref;
    private String path;

    private GitLabRepositoryValidateCodeownerFileFilterBuilder() {}

    public static GitLabRepositoryValidateCodeownerFileFilterBuilder builder() {
        return new GitLabRepositoryValidateCodeownerFileFilterBuilder();
    }

    public static GitLabRepositoryValidateCodeownerFileFilterBuilder builder(final GitLabRepositoryValidateCodeownerFileFilter from) {
        return new GitLabRepositoryValidateCodeownerFileFilterBuilder()
                .ref(from.ref())
                .path(from.path());
    }

    public GitLabRepositoryValidateCodeownerFileFilterBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabRepositoryValidateCodeownerFileFilterBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabRepositoryValidateCodeownerFileFilter build() {
        return new GitLabRepositoryValidateCodeownerFileFilter(ref, path);
    }
}
