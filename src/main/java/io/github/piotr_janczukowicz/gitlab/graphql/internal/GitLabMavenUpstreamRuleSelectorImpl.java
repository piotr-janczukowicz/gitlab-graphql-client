package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamPatternType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMavenUpstreamTargetCoordinate;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;

final class GitLabMavenUpstreamRuleSelectorImpl implements GitLabMavenUpstreamRuleSelector {

    private final Cursor cursor;

    GitLabMavenUpstreamRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String pattern() {
        return cursor.requiredScalar("pattern", LeafType.STRING);
    }

    @Override
    public GitLabMavenUpstreamPatternType patternType() {
        return cursor.requiredScalar(
                "patternType",
                LeafType.ofEnum(GitLabMavenUpstreamPatternType::of, GitLabMavenUpstreamPatternType.WILDCARD));
    }

    @Override
    public GitLabMavenUpstreamTargetCoordinate targetCoordinate() {
        return cursor.requiredScalar(
                "targetCoordinate",
                LeafType.ofEnum(GitLabMavenUpstreamTargetCoordinate::of, GitLabMavenUpstreamTargetCoordinate.GROUP_ID));
    }
}
