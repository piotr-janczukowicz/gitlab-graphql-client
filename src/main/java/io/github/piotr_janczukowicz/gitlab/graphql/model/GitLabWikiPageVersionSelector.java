package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.OffsetDateTime;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabWikiPageVersionSelector {

    @Nullable String authorName();

    @Nullable OffsetDateTime authoredDate();

    @Nullable String message();

    String sha();
}
