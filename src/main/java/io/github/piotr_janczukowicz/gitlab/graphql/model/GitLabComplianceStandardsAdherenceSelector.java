package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabComplianceStandardsAdherenceSelector {

    GitLabComplianceStandardsAdherenceCheckName checkName();

    String id();

    <R extends @Nullable Object> R project(Function<GitLabProjectSelector, R> selection);

    GitLabComplianceStandardsAdherenceStandard standard();

    GitLabComplianceStandardsAdherenceStatus status();

    Instant updatedAt();
}
