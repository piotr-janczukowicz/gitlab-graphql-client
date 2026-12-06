package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509CertificateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabX509IssuerSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabX509CertificateSelectorImpl implements GitLabX509CertificateSelector {

    private final Cursor cursor;

    GitLabX509CertificateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String certificateStatus() {
        return cursor.requiredScalar("certificateStatus", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String email() {
        return cursor.requiredScalar("email", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String serialNumber() {
        return cursor.requiredScalar("serialNumber", LeafType.STRING);
    }

    @Override
    public String subject() {
        return cursor.requiredScalar("subject", LeafType.STRING);
    }

    @Override
    public String subjectKeyIdentifier() {
        return cursor.requiredScalar("subjectKeyIdentifier", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R x509Issuer(final Function<GitLabX509IssuerSelector, R> selection) {
        return cursor.requiredObject("x509Issuer", child -> selection.apply(new GitLabX509IssuerSelectorImpl(child)));
    }
}
