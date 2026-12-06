package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabSecurityPolicyValidationErrorSelector {

    String field();

    @Nullable Integer index();

    String level();

    String message();

    @Nullable String title();
}
