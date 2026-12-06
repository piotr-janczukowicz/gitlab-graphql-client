package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommitSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCommitSignatureSelectorImpl implements GitLabCommitSignatureSelector {

    private final Cursor cursor;

    GitLabCommitSignatureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String commitSha() {
        return cursor.scalar("commitSha", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVerificationStatus verificationStatus() {
        return cursor.scalar(
                "verificationStatus",
                LeafType.ofEnum(GitLabVerificationStatus::of, GitLabVerificationStatus.UNVERIFIED));
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitLabCommitSignatureSelector.class, type, selection);
    }
}
