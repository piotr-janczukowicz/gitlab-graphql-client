package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionTagRuleSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerRegistryProtectionTagRulePermissionsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitLabContainerProtectionTagRuleSelectorImpl implements GitLabContainerProtectionTagRuleSelector {

    private final Cursor cursor;

    GitLabContainerProtectionTagRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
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

    @Override
    public String tagNamePattern() {
        return cursor.requiredScalar("tagNamePattern", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R userPermissions(
            final Function<GitLabContainerRegistryProtectionTagRulePermissionsSelector, R> selection) {
        return cursor.requiredObject(
                "userPermissions",
                child -> selection.apply(new GitLabContainerRegistryProtectionTagRulePermissionsSelectorImpl(child)));
    }
}
