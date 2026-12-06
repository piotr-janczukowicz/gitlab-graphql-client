package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchRuleExternalStatusCheckCreatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabExternalStatusCheckSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBranchRuleExternalStatusCheckCreatePayloadSelectorImpl
        implements GitLabBranchRuleExternalStatusCheckCreatePayloadSelector {

    private final Cursor cursor;

    GitLabBranchRuleExternalStatusCheckCreatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R externalStatusCheck(
            final Function<GitLabExternalStatusCheckSelector, R> selection) {
        return cursor.object(
                "externalStatusCheck", child -> selection.apply(new GitLabExternalStatusCheckSelectorImpl(child)));
    }
}
