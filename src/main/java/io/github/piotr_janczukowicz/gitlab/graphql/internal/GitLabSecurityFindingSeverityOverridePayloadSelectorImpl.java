package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPipelineSecurityReportFindingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityFindingSeverityOverridePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabSecurityFindingSeverityOverridePayloadSelectorImpl
        implements GitLabSecurityFindingSeverityOverridePayloadSelector {

    private final Cursor cursor;

    GitLabSecurityFindingSeverityOverridePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R securityFinding(
            final Function<GitLabPipelineSecurityReportFindingSelector, R> selection) {
        return cursor.object(
                "securityFinding",
                child -> selection.apply(new GitLabPipelineSecurityReportFindingSelectorImpl(child)));
    }
}
