package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabMetricImageSelector {

    @Nullable String fileName();

    @Nullable String filePath();

    String id();

    String iid();

    String url();
}
