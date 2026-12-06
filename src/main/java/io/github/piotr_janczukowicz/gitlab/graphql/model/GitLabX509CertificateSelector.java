package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabX509CertificateSelector {

    String certificateStatus();

    Instant createdAt();

    String email();

    String id();

    String serialNumber();

    String subject();

    String subjectKeyIdentifier();

    Instant updatedAt();

    <R extends @Nullable Object> R x509Issuer(Function<GitLabX509IssuerSelector, R> selection);
}
