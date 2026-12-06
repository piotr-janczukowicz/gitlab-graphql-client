package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabTestReportSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    Instant createdAt();

    String id();

    GitLabTestReportState state();

    @Nullable Boolean usesLegacyIid();
}
