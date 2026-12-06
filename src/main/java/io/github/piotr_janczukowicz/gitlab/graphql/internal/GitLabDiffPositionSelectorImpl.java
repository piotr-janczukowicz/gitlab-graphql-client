package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffPositionType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDiffRefsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabDiffPositionSelectorImpl implements GitLabDiffPositionSelector {

    private final Cursor cursor;

    GitLabDiffPositionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R diffRefs(final Function<GitLabDiffRefsSelector, R> selection) {
        return cursor.requiredObject("diffRefs", child -> selection.apply(new GitLabDiffRefsSelectorImpl(child)));
    }

    @Override
    public String filePath() {
        return cursor.requiredScalar("filePath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer height() {
        return cursor.scalar("height", LeafType.INT);
    }

    @Override
    public @Nullable Integer newLine() {
        return cursor.scalar("newLine", LeafType.INT);
    }

    @Override
    public @Nullable String newPath() {
        return cursor.scalar("newPath", LeafType.STRING);
    }

    @Override
    public @Nullable Integer oldLine() {
        return cursor.scalar("oldLine", LeafType.INT);
    }

    @Override
    public @Nullable String oldPath() {
        return cursor.scalar("oldPath", LeafType.STRING);
    }

    @Override
    public GitLabDiffPositionType positionType() {
        return cursor.requiredScalar(
                "positionType", LeafType.ofEnum(GitLabDiffPositionType::of, GitLabDiffPositionType.TEXT));
    }

    @Override
    public @Nullable Integer width() {
        return cursor.scalar("width", LeafType.INT);
    }

    @Override
    public @Nullable Integer x() {
        return cursor.scalar("x", LeafType.INT);
    }

    @Override
    public @Nullable Integer y() {
        return cursor.scalar("y", LeafType.INT);
    }
}
