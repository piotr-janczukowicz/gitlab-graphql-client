package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabAlertManagementAlertStatusCountsTypeSelector {

    @Nullable Integer acknowledged();

    @Nullable Integer all();

    @Nullable Integer ignored();

    @Nullable Integer open();

    @Nullable Integer resolved();

    @Nullable Integer triggered();
}
