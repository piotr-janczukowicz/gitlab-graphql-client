package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceFrameworkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceRequirementStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectComplianceRequirementStatusSelectorImpl
        implements GitLabProjectComplianceRequirementStatusSelector {

    private final Cursor cursor;

    GitLabProjectComplianceRequirementStatusSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R complianceFramework(
            final Function<GitLabComplianceFrameworkSelector, R> selection) {
        return cursor.requiredObject(
                "complianceFramework", child -> selection.apply(new GitLabComplianceFrameworkSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R complianceRequirement(
            final Function<GitLabComplianceRequirementSelector, R> selection) {
        return cursor.requiredObject(
                "complianceRequirement", child -> selection.apply(new GitLabComplianceRequirementSelectorImpl(child)));
    }

    @Override
    public int failCount() {
        return cursor.requiredScalar("failCount", LeafType.INT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public int notApplicableCount() {
        return cursor.requiredScalar("notApplicableCount", LeafType.INT);
    }

    @Override
    public int passCount() {
        return cursor.requiredScalar("passCount", LeafType.INT);
    }

    @Override
    public int pendingCount() {
        return cursor.requiredScalar("pendingCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
