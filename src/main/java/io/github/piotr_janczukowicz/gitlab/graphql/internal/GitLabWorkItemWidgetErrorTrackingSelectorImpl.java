package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStackTraceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabErrorTrackingStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetErrorTrackingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabWorkItemWidgetErrorTrackingSelectorImpl implements GitLabWorkItemWidgetErrorTrackingSelector {

    private final Cursor cursor;

    GitLabWorkItemWidgetErrorTrackingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable BigInteger identifier() {
        return cursor.scalar("identifier", LeafType.BIG_INTEGER);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stackTrace(
            final Paging paging, final Function<GitLabErrorTrackingStackTraceSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "stackTrace",
                child -> selection.apply(new GitLabErrorTrackingStackTraceSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable GitLabErrorTrackingStatus status() {
        return cursor.scalar(
                "status", LeafType.ofEnum(GitLabErrorTrackingStatus::of, GitLabErrorTrackingStatus.SUCCESS));
    }

    @Override
    public @Nullable GitLabWorkItemWidgetType type() {
        return cursor.scalar(
                "type", LeafType.ofEnum(GitLabWorkItemWidgetType::of, GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
