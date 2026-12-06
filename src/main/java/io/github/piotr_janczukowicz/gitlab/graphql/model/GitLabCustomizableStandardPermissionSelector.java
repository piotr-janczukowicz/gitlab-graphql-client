package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCustomizableStandardPermissionSelector {

    List<String> availableFor();

    @Nullable String description();

    List<GitLabAccessLevelEnum> enabledForGroupAccessLevels();

    List<GitLabAccessLevelEnum> enabledForProjectAccessLevels();

    String name();

    List<GitLabMemberRoleStandardPermission> requirements();

    GitLabMemberRoleStandardPermission value();
}
