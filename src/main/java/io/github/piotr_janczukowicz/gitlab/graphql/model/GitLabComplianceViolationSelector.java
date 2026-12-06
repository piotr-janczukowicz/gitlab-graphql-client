package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceViolationSelector {

    String id();

    <R extends @Nullable Object> R mergeRequest(Function<GitLabMergeRequestSelector, R> selection);

    GitLabComplianceViolationReason reason();

    GitLabComplianceViolationSeverity severityLevel();

    <R extends @Nullable Object> R violatingUser(Function<GitLabUserCoreSelector, R> selection);
}
