package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSecurityExclusionsFilterBuilder {

    private GitLabExclusionScannerEnum scanner;
    private GitLabExclusionTypeEnum type;
    private Boolean active;

    private GitLabProjectSecurityExclusionsFilterBuilder() {}

    public static GitLabProjectSecurityExclusionsFilterBuilder builder() {
        return new GitLabProjectSecurityExclusionsFilterBuilder();
    }

    public static GitLabProjectSecurityExclusionsFilterBuilder builder(final GitLabProjectSecurityExclusionsFilter from) {
        return new GitLabProjectSecurityExclusionsFilterBuilder()
                .scanner(from.scanner())
                .type(from.type())
                .active(from.active());
    }

    public GitLabProjectSecurityExclusionsFilterBuilder scanner(final GitLabExclusionScannerEnum scanner) {
        this.scanner = scanner;
        return this;
    }

    public GitLabProjectSecurityExclusionsFilterBuilder type(final GitLabExclusionTypeEnum type) {
        this.type = type;
        return this;
    }

    public GitLabProjectSecurityExclusionsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectSecurityExclusionsFilter build() {
        return new GitLabProjectSecurityExclusionsFilter(scanner, type, active);
    }
}
