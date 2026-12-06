package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl
        implements GitLabAgentPlatformSessionsAggregationResponseDimensionsSelector {

    private final Cursor cursor;

    GitLabAgentPlatformSessionsAggregationResponseDimensionsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable LocalDate createdEventAt(
            final GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "createdEventAt",
                LeafType.LOCAL_DATE,
                Argument.of("granularity", "String", filter.granularity()),
                Argument.of("origin", "Time", filter.origin()));
    }

    @Override
    public @Nullable LocalDate createdEventAt() {
        return createdEventAt(
                GitLabAgentPlatformSessionsAggregationResponseDimensionsCreatedEventAtFilterBuilder.builder()
                        .build());
    }

    @Override
    public @Nullable String flowType() {
        return cursor.scalar("flowType", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
