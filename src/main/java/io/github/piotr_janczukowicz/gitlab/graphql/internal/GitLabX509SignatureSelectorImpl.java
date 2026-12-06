package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVerificationStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509CertificateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509SignatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabX509SignatureSelectorImpl implements GitLabX509SignatureSelector {

    private final Cursor cursor;

    GitLabX509SignatureSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R user(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.object("user", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }

    @Override
    public @Nullable GitLabVerificationStatus verificationStatus() {
        return cursor.scalar(
                "verificationStatus",
                LeafType.ofEnum(GitLabVerificationStatus::of, GitLabVerificationStatus.UNVERIFIED));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R x509Certificate(
            final Function<GitLabX509CertificateSelector, R> selection) {
        return cursor.object("x509Certificate", child -> selection.apply(new GitLabX509CertificateSelectorImpl(child)));
    }
}
