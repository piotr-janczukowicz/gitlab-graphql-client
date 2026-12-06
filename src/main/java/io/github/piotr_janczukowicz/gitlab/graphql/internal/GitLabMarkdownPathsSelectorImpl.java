package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsAutocompleteSourcesPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsMarkdownPreviewPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMarkdownPathsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabMarkdownPathsSelectorImpl implements GitLabMarkdownPathsSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabMarkdownPathsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson autocompleteSourcesPath(final GitLabMarkdownPathsAutocompleteSourcesPathFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "autocompleteSourcesPath",
                LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                Argument.of("iid", TYPE_STRING, filter.iid()),
                Argument.of("workItemTypeId", TYPE_STRING, filter.workItemTypeId()));
    }

    @Override
    public @Nullable GitLabJson autocompleteSourcesPath() {
        return autocompleteSourcesPath(GitLabMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String markdownPreviewPath(final GitLabMarkdownPathsMarkdownPreviewPathFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("markdownPreviewPath", LeafType.STRING, Argument.of("iid", TYPE_STRING, filter.iid()));
    }

    @Override
    public @Nullable String markdownPreviewPath() {
        return markdownPreviewPath(
                GitLabMarkdownPathsMarkdownPreviewPathFilterBuilder.builder().build());
    }

    @Override
    public @Nullable String uploadsPath() {
        return cursor.scalar("uploadsPath", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabMarkdownPathsSelector.class, type, selection);
    }
}
