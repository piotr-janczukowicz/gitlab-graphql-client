package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTerraformStateProtectionRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUpdateTerraformStateProtectionRulePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabUpdateTerraformStateProtectionRulePayloadSelectorImpl
        implements GitLabUpdateTerraformStateProtectionRulePayloadSelector {

    private final Cursor cursor;

    GitLabUpdateTerraformStateProtectionRulePayloadSelectorImpl(final Cursor cursor) {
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
    public <R extends @Nullable Object> @Nullable R terraformStateProtectionRule(
            final Function<GitLabTerraformStateProtectionRuleSelector, R> selection) {
        return cursor.object(
                "terraformStateProtectionRule",
                child -> selection.apply(new GitLabTerraformStateProtectionRuleSelectorImpl(child)));
    }
}
