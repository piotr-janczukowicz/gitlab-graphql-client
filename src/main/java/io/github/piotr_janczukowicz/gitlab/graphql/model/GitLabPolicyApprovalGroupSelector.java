package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabPolicyApprovalGroupSelector {

    @Nullable String avatarUrl();

    String fullPath();

    String id();

    String webPath();

    String webUrl();
}
