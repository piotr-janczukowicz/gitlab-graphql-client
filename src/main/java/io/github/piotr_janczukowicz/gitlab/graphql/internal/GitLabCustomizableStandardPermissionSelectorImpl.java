package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomizableStandardPermissionSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMemberRoleStandardPermission;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabCustomizableStandardPermissionSelectorImpl implements GitLabCustomizableStandardPermissionSelector {

    private final Cursor cursor;

    GitLabCustomizableStandardPermissionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> availableFor() {
        return cursor.requiredScalarList("availableFor", LeafType.STRING);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public List<GitLabAccessLevelEnum> enabledForGroupAccessLevels() {
        return cursor.scalarList(
                "enabledForGroupAccessLevels",
                LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public List<GitLabAccessLevelEnum> enabledForProjectAccessLevels() {
        return cursor.scalarList(
                "enabledForProjectAccessLevels",
                LeafType.ofEnum(GitLabAccessLevelEnum::of, GitLabAccessLevelEnum.NO_ACCESS));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public List<GitLabMemberRoleStandardPermission> requirements() {
        return cursor.scalarList(
                "requirements",
                LeafType.ofEnum(
                        GitLabMemberRoleStandardPermission::of,
                        GitLabMemberRoleStandardPermission.APPLY_SECURITY_SCAN_PROFILES));
    }

    @Override
    public GitLabMemberRoleStandardPermission value() {
        return cursor.requiredScalar(
                "value",
                LeafType.ofEnum(
                        GitLabMemberRoleStandardPermission::of,
                        GitLabMemberRoleStandardPermission.APPLY_SECURITY_SCAN_PROFILES));
    }
}
