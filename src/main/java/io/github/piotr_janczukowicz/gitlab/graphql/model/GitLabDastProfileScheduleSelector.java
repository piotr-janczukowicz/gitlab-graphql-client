package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabDastProfileScheduleSelector {

    @Nullable Boolean active();

    <R extends @Nullable Object> @Nullable R cadence(Function<GitLabDastProfileCadenceSelector, R> selection);

    String id();

    @Nullable Instant nextRunAt();

    @Nullable Boolean ownerValid();

    @Nullable Instant startsAt();

    @Nullable String timezone();
}
