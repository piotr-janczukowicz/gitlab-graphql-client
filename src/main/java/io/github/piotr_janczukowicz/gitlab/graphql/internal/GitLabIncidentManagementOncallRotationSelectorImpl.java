package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallRotationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabIncidentManagementOncallShiftSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallParticipantTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationActivePeriodTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOncallRotationUnitEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabIncidentManagementOncallRotationSelectorImpl
        implements GitLabIncidentManagementOncallRotationSelector {

    private final Cursor cursor;

    GitLabIncidentManagementOncallRotationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R activePeriod(
            final Function<GitLabOncallRotationActivePeriodTypeSelector, R> selection) {
        return cursor.object(
                "activePeriod", child -> selection.apply(new GitLabOncallRotationActivePeriodTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant endsAt() {
        return cursor.scalar("endsAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable Integer length() {
        return cursor.scalar("length", LeafType.INT);
    }

    @Override
    public @Nullable GitLabOncallRotationUnitEnum lengthUnit() {
        return cursor.scalar(
                "lengthUnit", LeafType.ofEnum(GitLabOncallRotationUnitEnum::of, GitLabOncallRotationUnitEnum.HOURS));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> participants(
            final Paging paging, final Function<GitLabOncallParticipantTypeSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "participants",
                child -> selection.apply(new GitLabOncallParticipantTypeSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> shifts(
            final Instant startTime,
            final Instant endTime,
            final Paging paging,
            final Function<GitLabIncidentManagementOncallShiftSelector, R> selection) {
        requireNonNull(startTime, "startTime");
        requireNonNull(endTime, "endTime");
        requireNonNull(paging, "paging");
        return cursor.page(
                "shifts",
                child -> selection.apply(new GitLabIncidentManagementOncallShiftSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("startTime", "Time!", startTime),
                Argument.of("endTime", "Time!", endTime));
    }

    @Override
    public @Nullable Instant startsAt() {
        return cursor.scalar("startsAt", LeafType.INSTANT);
    }
}
