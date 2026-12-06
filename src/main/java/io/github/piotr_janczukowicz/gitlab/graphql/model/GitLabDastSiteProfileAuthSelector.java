package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDastSiteProfileAuthSelector {

    @Nullable Boolean enabled();

    @Nullable String password();

    @Nullable String passwordField();

    @Nullable String submitField();

    @Nullable String url();

    @Nullable String username();

    @Nullable String usernameField();
}
