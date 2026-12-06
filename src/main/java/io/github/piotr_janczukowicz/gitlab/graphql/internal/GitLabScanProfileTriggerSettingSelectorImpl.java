package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileConfigurationSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabScanProfileTriggerSettingSelectorImpl implements GitLabScanProfileTriggerSettingSelector {

    private final Cursor cursor;

    GitLabScanProfileTriggerSettingSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R configuration(
            final Function<GitLabScanProfileConfigurationSelector, R> selection) {
        return cursor.object(
                "configuration", child -> selection.apply(new GitLabScanProfileConfigurationSelectorImpl(child)));
    }

    @Override
    public GitLabScanProfileTriggerType triggerType() {
        return cursor.requiredScalar(
                "triggerType",
                LeafType.ofEnum(
                        GitLabScanProfileTriggerType::of, GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE));
    }
}
