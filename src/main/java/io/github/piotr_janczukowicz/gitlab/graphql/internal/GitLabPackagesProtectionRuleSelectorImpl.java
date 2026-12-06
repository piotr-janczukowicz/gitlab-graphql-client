package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleAccessLevelForDelete;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRulePackageType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPackagesProtectionRuleSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitLabPackagesProtectionRuleSelectorImpl implements GitLabPackagesProtectionRuleSelector {

    private final Cursor cursor;

    GitLabPackagesProtectionRuleSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabPackagesProtectionRuleAccessLevelForDelete minimumAccessLevelForDelete() {
        return cursor.scalar(
                "minimumAccessLevelForDelete",
                LeafType.ofEnum(
                        GitLabPackagesProtectionRuleAccessLevelForDelete::of,
                        GitLabPackagesProtectionRuleAccessLevelForDelete.OWNER));
    }

    @Override
    public @Nullable GitLabPackagesProtectionRuleAccessLevel minimumAccessLevelForPush() {
        return cursor.scalar(
                "minimumAccessLevelForPush",
                LeafType.ofEnum(
                        GitLabPackagesProtectionRuleAccessLevel::of,
                        GitLabPackagesProtectionRuleAccessLevel.MAINTAINER));
    }

    @Override
    public String packageNamePattern() {
        return cursor.requiredScalar("packageNamePattern", LeafType.STRING);
    }

    @Override
    public GitLabPackagesProtectionRulePackageType packageType() {
        return cursor.requiredScalar(
                "packageType",
                LeafType.ofEnum(
                        GitLabPackagesProtectionRulePackageType::of, GitLabPackagesProtectionRulePackageType.CONAN));
    }
}
