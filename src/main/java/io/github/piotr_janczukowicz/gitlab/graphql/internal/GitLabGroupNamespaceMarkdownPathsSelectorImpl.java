package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMarkdownPathsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabGroupNamespaceMarkdownPathsSelectorImpl implements GitLabGroupNamespaceMarkdownPathsSelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitLabGroupNamespaceMarkdownPathsSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable GitLabJson autocompleteSourcesPath(
            final GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar(
                "autocompleteSourcesPath",
                LeafType.ofValueUnion(GitLabJson.class, GitLabJson.of("")),
                Argument.of("iid", TYPE_STRING, filter.iid()),
                Argument.of("workItemTypeId", TYPE_STRING, filter.workItemTypeId()));
    }

    @Override
    public @Nullable GitLabJson autocompleteSourcesPath() {
        return autocompleteSourcesPath(GitLabGroupNamespaceMarkdownPathsAutocompleteSourcesPathFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String markdownPreviewPath(
            final GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.scalar("markdownPreviewPath", LeafType.STRING, Argument.of("iid", TYPE_STRING, filter.iid()));
    }

    @Override
    public @Nullable String markdownPreviewPath() {
        return markdownPreviewPath(GitLabGroupNamespaceMarkdownPathsMarkdownPreviewPathFilterBuilder.builder()
                .build());
    }

    @Override
    public @Nullable String uploadsPath() {
        return cursor.scalar("uploadsPath", LeafType.STRING);
    }
}
