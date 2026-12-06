package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityTrackedRefType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityTrackedRefSelectorImpl implements GitLabSecurityTrackedRefSelector {

    private final Cursor cursor;

    GitLabSecurityTrackedRefSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commit(final Function<GitLabCommitSelector, R> selection) {
        return cursor.object("commit", child -> selection.apply(new GitLabCommitSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isDefault() {
        return cursor.requiredScalar("isDefault", LeafType.BOOLEAN);
    }

    @Override
    public boolean isProtected() {
        return cursor.requiredScalar("isProtected", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitLabSecurityTrackedRefType refType() {
        return cursor.requiredScalar(
                "refType", LeafType.ofEnum(GitLabSecurityTrackedRefType::of, GitLabSecurityTrackedRefType.BRANCH));
    }

    @Override
    public GitLabSecurityTrackedRefState state() {
        return cursor.requiredScalar(
                "state", LeafType.ofEnum(GitLabSecurityTrackedRefState::of, GitLabSecurityTrackedRefState.TRACKED));
    }

    @Override
    public Instant trackedAt() {
        return cursor.requiredScalar("trackedAt", LeafType.INSTANT);
    }

    @Override
    public int vulnerabilitiesCount() {
        return cursor.requiredScalar("vulnerabilitiesCount", LeafType.INT);
    }
}
