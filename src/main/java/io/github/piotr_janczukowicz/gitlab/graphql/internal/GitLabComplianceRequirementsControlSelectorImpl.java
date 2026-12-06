package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceRequirementsControlSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceRequirementsControlSelectorImpl implements GitLabComplianceRequirementsControlSelector {

    private final Cursor cursor;

    GitLabComplianceRequirementsControlSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R complianceRequirement(
            final Function<GitLabComplianceRequirementSelector, R> selection) {
        return cursor.object(
                "complianceRequirement", child -> selection.apply(new GitLabComplianceRequirementSelectorImpl(child)));
    }

    @Override
    public String controlType() {
        return cursor.requiredScalar("controlType", LeafType.STRING);
    }

    @Override
    public @Nullable String expression() {
        return cursor.scalar("expression", LeafType.STRING);
    }

    @Override
    public @Nullable String externalControlName() {
        return cursor.scalar("externalControlName", LeafType.STRING);
    }

    @Override
    public @Nullable String externalUrl() {
        return cursor.scalar("externalUrl", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public boolean pingEnabled() {
        return cursor.requiredScalar("pingEnabled", LeafType.BOOLEAN);
    }
}
