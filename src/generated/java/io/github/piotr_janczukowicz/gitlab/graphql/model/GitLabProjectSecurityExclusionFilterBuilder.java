package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityExclusionFilterBuilder {

    private GitLabExclusionScannerEnum scanner;
    private GitLabExclusionTypeEnum type;
    private Boolean active;

    private GitLabProjectSecurityExclusionFilterBuilder() {}

    public static GitLabProjectSecurityExclusionFilterBuilder builder() {
        return new GitLabProjectSecurityExclusionFilterBuilder();
    }

    public static GitLabProjectSecurityExclusionFilterBuilder builder(final GitLabProjectSecurityExclusionFilter from) {
        return new GitLabProjectSecurityExclusionFilterBuilder()
                .scanner(from.scanner())
                .type(from.type())
                .active(from.active());
    }

    public GitLabProjectSecurityExclusionFilterBuilder scanner(final GitLabExclusionScannerEnum scanner) {
        this.scanner = scanner;
        return this;
    }

    public GitLabProjectSecurityExclusionFilterBuilder type(final GitLabExclusionTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabProjectSecurityExclusionFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectSecurityExclusionFilter build() {
        return new GitLabProjectSecurityExclusionFilter(scanner, type, active);
    }
}
