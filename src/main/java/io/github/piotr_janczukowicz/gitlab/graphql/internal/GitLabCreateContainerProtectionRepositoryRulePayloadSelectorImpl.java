package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionRepositoryRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCreateContainerProtectionRepositoryRulePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabCreateContainerProtectionRepositoryRulePayloadSelectorImpl
        implements GitLabCreateContainerProtectionRepositoryRulePayloadSelector {

    private final Cursor cursor;

    GitLabCreateContainerProtectionRepositoryRulePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R containerProtectionRepositoryRule(
            final Function<GitLabContainerProtectionRepositoryRuleSelector, R> selection) {
        return cursor.object(
                "containerProtectionRepositoryRule",
                child -> selection.apply(new GitLabContainerProtectionRepositoryRuleSelectorImpl(child)));
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }
}
