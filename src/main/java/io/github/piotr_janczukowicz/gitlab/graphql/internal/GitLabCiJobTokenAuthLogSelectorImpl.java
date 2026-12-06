package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAccessibleProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiJobTokenAuthLogSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCiJobTokenAuthLogSelectorImpl implements GitLabCiJobTokenAuthLogSelector {

    private final Cursor cursor;

    GitLabCiJobTokenAuthLogSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant lastAuthorizedAt() {
        return cursor.requiredScalar("lastAuthorizedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R originProject(
            final Function<GitLabCiJobTokenAccessibleProjectSelector, R> selection) {
        return cursor.requiredObject(
                "originProject", child -> selection.apply(new GitLabCiJobTokenAccessibleProjectSelectorImpl(child)));
    }
}
