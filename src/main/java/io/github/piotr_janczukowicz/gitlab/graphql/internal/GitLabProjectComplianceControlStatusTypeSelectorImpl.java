package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceControlStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectComplianceControlStatusTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabProjectComplianceControlStatusTypeSelectorImpl
        implements GitLabProjectComplianceControlStatusTypeSelector {

    private final Cursor cursor;

    GitLabProjectComplianceControlStatusTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> R complianceRequirementsControl(
            final Function<GitLabComplianceRequirementsControlSelector, R> selection) {
        return cursor.requiredObject(
                "complianceRequirementsControl",
                child -> selection.apply(new GitLabComplianceRequirementsControlSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public GitLabProjectComplianceControlStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(GitLabProjectComplianceControlStatus::of, GitLabProjectComplianceControlStatus.PASS));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
