package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworksNeedingAttentionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceFrameworksNeedingAttentionSelectorImpl
        implements GitLabComplianceFrameworksNeedingAttentionSelector {

    private final Cursor cursor;

    GitLabComplianceFrameworksNeedingAttentionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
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

    @Override
    public int projectsCount() {
        return cursor.requiredScalar("projectsCount", LeafType.INT);
    }

    @Override
    public int requirementsCount() {
        return cursor.requiredScalar("requirementsCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> List<R> requirementsWithoutControls(
            final Function<GitLabComplianceRequirementSelector, R> selection) {
        return cursor.list(
                "requirementsWithoutControls",
                child -> selection.apply(new GitLabComplianceRequirementSelectorImpl(child)));
    }
}
