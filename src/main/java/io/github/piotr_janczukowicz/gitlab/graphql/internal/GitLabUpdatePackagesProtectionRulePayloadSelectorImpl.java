package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdatePackagesProtectionRulePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdatePackagesProtectionRulePayloadSelectorImpl
        implements GitLabUpdatePackagesProtectionRulePayloadSelector {

    private final Cursor cursor;

    GitLabUpdatePackagesProtectionRulePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R packageProtectionRule(
            final Function<GitLabPackagesProtectionRuleSelector, R> selection) {
        return cursor.object(
                "packageProtectionRule", child -> selection.apply(new GitLabPackagesProtectionRuleSelectorImpl(child)));
    }
}
