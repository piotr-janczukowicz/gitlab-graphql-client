package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabProjectFeatureAccessSelector {

    @Nullable Integer integerValue();

    @Nullable GitLabProjectFeatureAccessLevel stringValue();
}
