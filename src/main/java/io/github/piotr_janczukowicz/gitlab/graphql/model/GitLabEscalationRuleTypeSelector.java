package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabEscalationRuleTypeSelector {

    @Nullable Integer elapsedTimeSeconds();

    @Nullable String id();

    <R extends @Nullable Object> @Nullable R oncallSchedule(
            Function<GitLabIncidentManagementOncallScheduleSelector, R> selection);

    @Nullable GitLabEscalationRuleStatus status();

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);
}
