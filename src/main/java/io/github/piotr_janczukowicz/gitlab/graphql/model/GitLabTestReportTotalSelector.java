package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabTestReportTotalSelector {

    @Nullable Integer count();

    @Nullable Integer error();

    @Nullable Integer failed();

    @Nullable Integer skipped();

    @Nullable Integer success();

    @Nullable String suiteError();

    @Nullable Double time();
}
