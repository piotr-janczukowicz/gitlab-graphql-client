package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateContainerProtectionTagRulePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCreateContainerProtectionTagRulePayloadSelectorImpl
        implements GitLabCreateContainerProtectionTagRulePayloadSelector {

    private final Cursor cursor;

    GitLabCreateContainerProtectionTagRulePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containerProtectionTagRule(
            final Function<GitLabContainerProtectionTagRuleSelector, R> selection) {
        return cursor.object(
                "containerProtectionTagRule",
                child -> selection.apply(new GitLabContainerProtectionTagRuleSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
