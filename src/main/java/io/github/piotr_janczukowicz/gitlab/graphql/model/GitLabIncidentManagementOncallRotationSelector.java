package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabIncidentManagementOncallRotationSelector {

    <R extends @Nullable Object> @Nullable R activePeriod(
            Function<GitLabOncallRotationActivePeriodTypeSelector, R> selection);

    @Nullable Instant endsAt();

    String id();

    @Nullable Integer length();

    @Nullable GitLabOncallRotationUnitEnum lengthUnit();

    String name();

    <R extends @Nullable Object> Connection<R> participants(
            Paging paging, Function<GitLabOncallParticipantTypeSelector, R> selection);

    <R extends @Nullable Object> Connection<R> shifts(
            Instant startTime,
            Instant endTime,
            Paging paging,
            Function<GitLabIncidentManagementOncallShiftSelector, R> selection);

    @Nullable Instant startsAt();
}
