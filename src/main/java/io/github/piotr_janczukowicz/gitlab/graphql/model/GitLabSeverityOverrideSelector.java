package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSeverityOverrideSelector {

    <R extends @Nullable Object> R author(Function<GitLabUserCoreSelector, R> selection);

    @Nullable Instant createdAt();

    GitLabVulnerabilitySeverity newSeverity();

    GitLabVulnerabilitySeverity originalSeverity();
}
