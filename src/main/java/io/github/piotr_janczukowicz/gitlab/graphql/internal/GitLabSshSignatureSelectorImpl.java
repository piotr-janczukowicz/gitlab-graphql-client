package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabKeySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSshSignatureSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSshSignatureSelectorImpl implements GitLabSshSignatureSelector {

    private final Cursor cursor;

    GitLabSshSignatureSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String commitSha() {
        return cursor.scalar("commitSha", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R key(final Function<GitLabKeySelector, R> selection) {
        return cursor.object("key", child -> selection.apply(new GitLabKeySelectorImpl(child)));
    }

    @Override
    public @Nullable String keyFingerprintSha256() {
        return cursor.scalar("keyFingerprintSha256", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.object("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVerificationStatus verificationStatus() {
        return cursor.scalar(
                "verificationStatus",
                LeafType.ofEnum(GitLabVerificationStatus::of, GitLabVerificationStatus.UNVERIFIED));
    }
}
