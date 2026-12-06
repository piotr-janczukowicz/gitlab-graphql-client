package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchRuleSquashOptionUpdatePayloadSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSquashOptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabBranchRuleSquashOptionUpdatePayloadSelectorImpl
        implements GitLabBranchRuleSquashOptionUpdatePayloadSelector {

    private final Cursor cursor;

    GitLabBranchRuleSquashOptionUpdatePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R squashOption(
            final Function<GitLabSquashOptionSelector, R> selection) {
        return cursor.object("squashOption", child -> selection.apply(new GitLabSquashOptionSelectorImpl(child)));
    }
}
