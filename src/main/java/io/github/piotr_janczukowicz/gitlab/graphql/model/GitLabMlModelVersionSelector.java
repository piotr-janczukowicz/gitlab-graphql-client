package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMlModelVersionSelector {

    <R extends @Nullable Object> R links(Function<GitLabMlModelVersionLinksSelector, R> selection);

    @Nullable Integer artifactsCount();

    <R extends @Nullable Object> @Nullable R author(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R candidate(Function<GitLabMlCandidateSelector, R> selection);

    Instant createdAt();

    @Nullable String description();

    @Nullable String descriptionHtml();

    String id();

    String packageId();

    String version();
}
