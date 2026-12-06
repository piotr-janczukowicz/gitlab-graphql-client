package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMttrOverTimeBySeveritySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVulnerabilitySeverity;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabMttrOverTimeBySeveritySelectorImpl implements GitLabMttrOverTimeBySeveritySelector {

    private final Cursor cursor;

    GitLabMttrOverTimeBySeveritySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int count() {
        return cursor.requiredScalar("count", LeafType.INT);
    }

    @Override
    public @Nullable Double mttr() {
        return cursor.scalar("mttr", LeafType.FLOAT);
    }

    @Override
    public GitLabVulnerabilitySeverity severity() {
        return cursor.requiredScalar(
                "severity", LeafType.ofEnum(GitLabVulnerabilitySeverity::of, GitLabVulnerabilitySeverity.INFO));
    }

    @Override
    public double sumDays() {
        return cursor.requiredScalar("sumDays", LeafType.FLOAT);
    }
}
