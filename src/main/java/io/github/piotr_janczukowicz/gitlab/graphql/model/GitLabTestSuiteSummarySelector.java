package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabTestSuiteSummarySelector {

    List<String> buildIds();

    @Nullable Integer errorCount();

    @Nullable Integer failedCount();

    @Nullable String name();

    @Nullable Integer skippedCount();

    @Nullable Integer successCount();

    @Nullable String suiteError();

    @Nullable Integer totalCount();

    @Nullable Double totalTime();
}
