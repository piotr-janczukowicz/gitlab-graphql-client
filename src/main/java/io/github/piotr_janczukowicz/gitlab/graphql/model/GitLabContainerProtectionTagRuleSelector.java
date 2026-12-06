package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabContainerProtectionTagRuleSelector {

    String id();

    boolean immutable();

    @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForDelete();

    @Nullable GitLabContainerProtectionTagRuleAccessLevel minimumAccessLevelForPush();

    String tagNamePattern();

    <R extends @Nullable Object> R userPermissions(
            Function<GitLabContainerRegistryProtectionTagRulePermissionsSelector, R> selection);
}
