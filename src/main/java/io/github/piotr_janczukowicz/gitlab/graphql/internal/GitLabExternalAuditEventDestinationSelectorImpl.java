package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAuditEventStreamingHttpNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalAuditEventDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabExternalAuditEventDestinationSelectorImpl implements GitLabExternalAuditEventDestinationSelector {

    private final Cursor cursor;

    GitLabExternalAuditEventDestinationSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> R group(final Function<GitLabGroupSelector, R> selection) {
        return cursor.requiredObject("group", child -> selection.apply(new GitLabGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> headers(
            final Paging paging, final Function<GitLabAuditEventStreamingHeaderSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "headers",
                child -> selection.apply(new GitLabAuditEventStreamingHeaderSelectorImpl(child)),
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
    public <R extends @Nullable Object> @Nullable R namespaceFilter(
            final Function<GitLabAuditEventStreamingHttpNamespaceFilterSelector, R> selection) {
        return cursor.object(
                "namespaceFilter",
                child -> selection.apply(new GitLabAuditEventStreamingHttpNamespaceFilterSelectorImpl(child)));
    }

    @Override
    public String verificationToken() {
        return cursor.requiredScalar("verificationToken", LeafType.STRING);
    }
}
