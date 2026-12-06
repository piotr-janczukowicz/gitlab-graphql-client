package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabDiffRefsSelector {

    @Nullable String baseSha();

    String headSha();

    String startSha();
}
