package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabContainerProtectionAccessLevelSelector {

    boolean immutable();

    @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForDelete();

    @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForPush();
}
