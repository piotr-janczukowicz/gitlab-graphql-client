package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabInheritedCiVariableSelector {

    @Nullable String description();

    @Nullable String environmentScope();

    @Nullable String groupCiCdSettingsPath();

    @Nullable String groupName();

    @Nullable Boolean hidden();

    String id();

    @Nullable String key();

    @Nullable Boolean masked();

    @Nullable Boolean isProtected();

    @Nullable Boolean raw();

    @Nullable GitLabCiVariableType variableType();
}
