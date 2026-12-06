package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSecurityRefInputBuilder {

    private String name;
    private GitLabSecurityTrackedRefType refType;

    private GitLabSecurityRefInputBuilder() {}

    public static GitLabSecurityRefInputBuilder builder() {
        return new GitLabSecurityRefInputBuilder();
    }

    public static GitLabSecurityRefInputBuilder builder(final GitLabSecurityRefInput from) {
        return new GitLabSecurityRefInputBuilder()
                .name(from.name())
                .refType(from.refType());
    }

    public GitLabSecurityRefInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabSecurityRefInputBuilder refType(final GitLabSecurityTrackedRefType refType) {
        this.refType = refType;
        return this;
    }

    public GitLabSecurityRefInput build() {
        return new GitLabSecurityRefInput(name, refType);
    }
}
