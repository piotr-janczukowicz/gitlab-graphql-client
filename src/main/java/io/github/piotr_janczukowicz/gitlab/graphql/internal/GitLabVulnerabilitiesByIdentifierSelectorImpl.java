package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesByIdentifierSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerabilitiesByIdentifierSelectorImpl implements GitLabVulnerabilitiesByIdentifierSelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesByIdentifierSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> List<R> bySeverity(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.list(
                "bySeverity", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer count() {
        return cursor.scalar("count", LeafType.INT);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String url() {
        return cursor.scalar("url", LeafType.STRING);
    }
}
