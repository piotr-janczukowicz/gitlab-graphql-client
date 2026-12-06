package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectNamespaceMarkdownPathsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabProjectNamespaceMarkdownPathsSelectorImpl implements GitLabProjectNamespaceMarkdownPathsSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabProjectNamespaceMarkdownPathsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson autocompleteSourcesPath(
            final GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "autocompleteSourcesPath",
                LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                Argument.of("iid", TYPE_STRING, filter.iid()),
                Argument.of("workItemTypeId", TYPE_STRING, filter.workItemTypeId()));
    }

    @Override
    public @Nullable GitLabJson autocompleteSourcesPath() {
        return autocompleteSourcesPath(GitLabProjectNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String markdownPreviewPath(
            final GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("markdownPreviewPath", LeafType.STRING, Argument.of("iid", TYPE_STRING, filter.iid()));
    }

    @Override
    public @Nullable String markdownPreviewPath() {
        return markdownPreviewPath(GitLabProjectNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String uploadsPath() {
        return cursor.scalar("uploadsPath", LeafType.STRING);
    }
}
