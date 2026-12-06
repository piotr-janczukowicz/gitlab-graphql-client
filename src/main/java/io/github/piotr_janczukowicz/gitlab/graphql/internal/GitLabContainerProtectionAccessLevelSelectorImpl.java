package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleAccessLevel;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabContainerProtectionAccessLevelSelectorImpl implements GitLabContainerProtectionAccessLevelSelector {

    private final Cursor cursor;

    GitLabContainerProtectionAccessLevelSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean immutable() {
        return cursor.requiredScalar("immutable", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForDelete() {
        return cursor.scalar(
                "minimumAccessLevelForDelete",
                LeafType.ofEnum(
                        GitLabContainerProtectionTagRuleAccessLevel::of,
                        GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER));
    }

    @Override
    public @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForPush() {
        return cursor.scalar(
                "minimumAccessLevelForPush",
                LeafType.ofEnum(
                        GitLabContainerProtectionTagRuleAccessLevel::of,
                        GitLabContainerProtectionTagRuleAccessLevel.MAINTAINER));
    }
}
