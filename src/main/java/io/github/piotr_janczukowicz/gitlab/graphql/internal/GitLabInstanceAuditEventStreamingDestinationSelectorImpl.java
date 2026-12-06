package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventNamespaceFilterSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabInstanceAuditEventStreamingDestinationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabInstanceAuditEventStreamingDestinationSelectorImpl
        implements GitLabInstanceAuditEventStreamingDestinationSelector {

    private final Cursor cursor;

    GitLabInstanceAuditEventStreamingDestinationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean active() {
        return cursor.requiredScalar("active", LeafType.BOOLEAN);
    }

    @Override
    public String category() {
        return cursor.requiredScalar("category", LeafType.STRING);
    }

    @Override
    public GitLabJson config() {
        return cursor.requiredScalar("config", LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")));
    }

    @Override
    public List<String> eventTypeFilters() {
        return cursor.requiredScalarList("eventTypeFilters", LeafType.STRING);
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
    public <R extends @Nullable Object> List<R> namespaceFilters(
            final Function<GitLabInstanceAuditEventNamespaceFilterSelector, R> selection) {
        return cursor.list(
                "namespaceFilters",
                child -> selection.apply(new GitLabInstanceAuditEventNamespaceFilterSelectorImpl(child)));
    }

    @Override
    public String secretToken() {
        return cursor.requiredScalar("secretToken", LeafType.STRING);
    }
}
