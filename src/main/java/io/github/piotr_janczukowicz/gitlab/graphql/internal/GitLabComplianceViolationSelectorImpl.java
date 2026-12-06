package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabComplianceViolationSeverity;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabComplianceViolationSelectorImpl implements GitLabComplianceViolationSelector {

    private final Cursor cursor;

    GitLabComplianceViolationSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R mergeRequest(final Function<GitLabMergeRequestSelector, R> selection) {
        return cursor.requiredObject(
                "mergeRequest", child -> selection.apply(new GitLabMergeRequestSelectorImpl(child)));
    }

    @Override
    public GitLabComplianceViolationReason reason() {
        return cursor.requiredScalar(
                "reason",
                LeafType.ofEnum(
                        GitLabComplianceViolationReason::of,
                        GitLabComplianceViolationReason.APPROVED_BY_MERGE_REQUEST_AUTHOR));
    }

    @Override
    public GitLabComplianceViolationSeverity severityLevel() {
        return cursor.requiredScalar(
                "severityLevel",
                LeafType.ofEnum(GitLabComplianceViolationSeverity::of, GitLabComplianceViolationSeverity.INFO));
    }

    @Override
    public <R extends @Nullable Object> R violatingUser(final Function<GitLabUserCoreSelector, R> selection) {
        return cursor.requiredObject("violatingUser", child -> selection.apply(new GitLabUserCoreSelectorImpl(child)));
    }
}
