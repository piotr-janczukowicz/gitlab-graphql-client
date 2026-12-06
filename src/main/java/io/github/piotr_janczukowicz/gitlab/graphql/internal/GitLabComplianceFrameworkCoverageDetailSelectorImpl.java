package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkCoverageDetailSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceFrameworkCoverageDetailSelectorImpl
        implements GitLabComplianceFrameworkCoverageDetailSelector {

    private final Cursor cursor;

    GitLabComplianceFrameworkCoverageDetailSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public int coveredCount() {
        return cursor.requiredScalar("coveredCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R framework(final Function<GitLabComplianceFrameworkSelector, R> selection) {
        return cursor.requiredObject(
                "framework", child -> selection.apply(new GitLabComplianceFrameworkSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }
}
