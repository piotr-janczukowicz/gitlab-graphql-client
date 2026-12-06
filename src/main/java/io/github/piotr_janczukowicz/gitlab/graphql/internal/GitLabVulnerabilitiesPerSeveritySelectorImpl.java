package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesPerSeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverityCountSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabVulnerabilitiesPerSeveritySelectorImpl implements GitLabVulnerabilitiesPerSeveritySelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesPerSeveritySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R critical(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.object(
                "critical", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R high(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.object("high", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R info(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.object("info", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R low(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.object("low", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R medium(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.object(
                "medium", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R unknown(
            final Function<GitLabVulnerabilitySeverityCountSelector, R> selection) {
        return cursor.object(
                "unknown", child -> selection.apply(new GitLabVulnerabilitySeverityCountSelectorImpl(child)));
    }
}
