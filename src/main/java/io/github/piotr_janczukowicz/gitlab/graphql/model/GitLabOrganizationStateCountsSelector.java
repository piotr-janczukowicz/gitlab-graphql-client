package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabOrganizationStateCountsSelector {

    @Nullable Integer active();

    @Nullable Integer all();

    @Nullable Integer inactive();
}
