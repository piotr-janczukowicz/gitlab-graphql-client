package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionRepositoryRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabContainerProtectionRepositoryRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabContainerProtectionRepositoryRuleSelectorImpl
        implements GitLabContainerProtectionRepositoryRuleSelector {

    private final Cursor cursor;

    GitLabContainerProtectionRepositoryRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForDelete() {
        return cursor.scalar(
                "minimumAccessLevelForDelete",
                LeafType.ofEnum(
                        GitLabContainerProtectionRepositoryRuleAccessLevel::of,
                        GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER));
    }

    @Override
    public @Nullable GitLabContainerProtectionRepositoryRuleAccessLevel minimumAccessLevelForPush() {
        return cursor.scalar(
                "minimumAccessLevelForPush",
                LeafType.ofEnum(
                        GitLabContainerProtectionRepositoryRuleAccessLevel::of,
                        GitLabContainerProtectionRepositoryRuleAccessLevel.MAINTAINER));
    }

    @Override
    public String repositoryPathPattern() {
        return cursor.requiredScalar("repositoryPathPattern", LeafType.STRING);
    }
}
