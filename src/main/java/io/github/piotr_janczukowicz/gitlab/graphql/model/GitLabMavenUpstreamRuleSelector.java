package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.time.Instant;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabMavenUpstreamRuleSelector {

    Instant createdAt();

    String id();

    String pattern();

    GitLabMavenUpstreamPatternType patternType();

    GitLabMavenUpstreamTargetCoordinate targetCoordinate();
}
