package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabX509IssuerSelector {

    @Nullable Instant createdAt();

    @Nullable String crlUrl();

    @Nullable String id();

    @Nullable String subject();

    @Nullable String subjectKeyIdentifier();

    @Nullable Instant updatedAt();
}
