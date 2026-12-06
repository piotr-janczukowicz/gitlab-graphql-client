package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRefType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSubmoduleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeEntrySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeLastCommitFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeLastCommitFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTreeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabTreeSelectorImpl implements GitLabTreeSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";

    private final Cursor cursor;

    GitLabTreeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> blobs(
            final Paging paging, final Function<GitLabBlobSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "blobs",
                child -> selection.apply(new GitLabBlobSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastCommit(
            final GitLabTreeLastCommitFilter filter, final Function<GitLabCommitSelector, R> selection) {
        requireNonNull(filter, "filter");
        return cursor.object(
                "lastCommit",
                child -> selection.apply(new GitLabCommitSelectorImpl(child)),
                Argument.of("path", TYPE_STRING, filter.path()),
                Argument.of("ref", TYPE_STRING, filter.ref()),
                Argument.of("refType", "RefType", filter.refType(), GitLabRefType::value));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R lastCommit(final Function<GitLabCommitSelector, R> selection) {
        return lastCommit(GitLabTreeLastCommitFilterBuilder.builder().build(), selection);
    }

    @Override
    public @Nullable String permalinkPath() {
        return cursor.scalar("permalinkPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> submodules(
            final Paging paging, final Function<GitLabSubmoduleSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "submodules",
                child -> selection.apply(new GitLabSubmoduleSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> trees(
            final Paging paging, final Function<GitLabTreeEntrySelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "trees",
                child -> selection.apply(new GitLabTreeEntrySelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }
}
