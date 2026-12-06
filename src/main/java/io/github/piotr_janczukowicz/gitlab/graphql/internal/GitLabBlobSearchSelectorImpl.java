package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBlobSearchSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchBlobFileTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSearchType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBlobSearchSelectorImpl implements GitLabBlobSearchSelector {

    private final Cursor cursor;

    GitLabBlobSearchSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Double durationS() {
        return cursor.scalar("durationS", LeafType.FLOAT);
    }

    @Override
    public @Nullable Integer fileCount() {
        return cursor.scalar("fileCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> files(final Function<GitLabSearchBlobFileTypeSelector, R> selection) {
        return cursor.list("files", child -> selection.apply(new GitLabSearchBlobFileTypeSelectorImpl(child)));
    }

    @Override
    public @Nullable Integer matchCount() {
        return cursor.scalar("matchCount", LeafType.INT);
    }

    @Override
    public @Nullable Integer perPage() {
        return cursor.scalar("perPage", LeafType.INT);
    }

    @Override
    public @Nullable GitLabSearchLevel searchLevel() {
        return cursor.scalar("searchLevel", LeafType.ofEnum(GitLabSearchLevel::of, GitLabSearchLevel.PROJECT));
    }

    @Override
    public @Nullable GitLabSearchType searchType() {
        return cursor.scalar("searchType", LeafType.ofEnum(GitLabSearchType::of, GitLabSearchType.BASIC));
    }
}
