package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCommitDataSelector {

    String ageMapClass();

    String authorAvatar();

    String commitAuthorLink();

    String commitLink();

    @Nullable String previousBlamePath();

    @Nullable String projectBlameLink();

    String timeAgoTooltip();
}
