package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventsStreamingInstanceHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitLabInstanceExternalAuditEventDestinationSelectorImpl
        implements GitLabInstanceExternalAuditEventDestinationSelector {

    private final Cursor cursor;

    GitLabInstanceExternalAuditEventDestinationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public String destinationUrl() {
        return cursor.requiredScalar("destinationUrl", LeafType.STRING);
    }

    @Override
    public List<String> eventTypeFilters() {
        return cursor.requiredScalarList("eventTypeFilters", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> headers(
            final Paging paging, final Function<GitLabAuditEventsStreamingInstanceHeaderSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "headers",
                child -> selection.apply(new GitLabAuditEventsStreamingInstanceHeaderSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String verificationToken() {
        return cursor.requiredScalar("verificationToken", LeafType.STRING);
    }
}
