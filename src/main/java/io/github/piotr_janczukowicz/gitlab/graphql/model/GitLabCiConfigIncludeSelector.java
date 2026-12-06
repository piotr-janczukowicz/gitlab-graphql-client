package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabCiConfigIncludeSelector {

    @Nullable String blob();

    @Nullable String contextProject();

    @Nullable String contextSha();

    @Nullable GitLabJson extra();

    @Nullable String location();

    @Nullable String raw();

    @Nullable GitLabCiConfigIncludeType type();
}
