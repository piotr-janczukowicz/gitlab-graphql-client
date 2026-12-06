package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageHelmDependencyTypeSelector {

    @Nullable String alias();

    @Nullable String condition();

    @Nullable Boolean enabled();

    List<GitLabJson> importValues();

    @Nullable String name();

    @Nullable String repository();

    List<String> tags();

    @Nullable String version();
}
