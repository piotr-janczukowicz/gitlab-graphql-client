package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitiesResolvedBySourceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilityResolutionSource;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;

final class GitLabVulnerabilitiesResolvedBySourceSelectorImpl implements GitLabVulnerabilitiesResolvedBySourceSelector {

    private final Cursor cursor;

    GitLabVulnerabilitiesResolvedBySourceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public GitLabVulnerabilityResolutionSource source() {
        return cursor.requiredScalar(
                "source",
                LeafType.ofEnum(GitLabVulnerabilityResolutionSource::of, GitLabVulnerabilityResolutionSource.AI));
    }
}
