package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceCheckName;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStandard;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceStandardsAdherenceStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceStandardsAdherenceSelectorImpl implements GitLabComplianceStandardsAdherenceSelector {

    private final Cursor cursor;

    GitLabComplianceStandardsAdherenceSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitLabComplianceStandardsAdherenceCheckName checkName() {
        return cursor.requiredScalar(
                "checkName",
                LeafType.ofEnum(
                        GitLabComplianceStandardsAdherenceCheckName::of,
                        GitLabComplianceStandardsAdherenceCheckName.PREVENT_APPROVAL_BY_MERGE_REQUEST_AUTHOR));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R project(final Function<GitLabProjectSelector, R> selection) {
        return cursor.requiredObject("project", child -> selection.apply(new GitLabProjectSelectorImpl(child)));
    }

    @Override
    public GitLabComplianceStandardsAdherenceStandard standard() {
        return cursor.requiredScalar(
                "standard",
                LeafType.ofEnum(
                        GitLabComplianceStandardsAdherenceStandard::of,
                        GitLabComplianceStandardsAdherenceStandard.GITLAB));
    }

    @Override
    public GitLabComplianceStandardsAdherenceStatus status() {
        return cursor.requiredScalar(
                "status",
                LeafType.ofEnum(
                        GitLabComplianceStandardsAdherenceStatus::of,
                        GitLabComplianceStandardsAdherenceStatus.SUCCESS));
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }
}
