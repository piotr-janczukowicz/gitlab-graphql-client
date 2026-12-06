package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabPackageHelmMetadataTypeSelector {

    @Nullable GitLabJson annotations();

    String apiVersion();

    @Nullable String appVersion();

    @Nullable String condition();

    <R extends @Nullable Object> List<R> dependencies(Function<GitLabPackageHelmDependencyTypeSelector, R> selection);

    @Nullable Boolean deprecated();

    @Nullable String description();

    @Nullable String home();

    @Nullable String icon();

    List<String> keywords();

    @Nullable String kubeVersion();

    <R extends @Nullable Object> List<R> maintainers(Function<GitLabPackageHelmMaintainerTypeSelector, R> selection);

    String name();

    List<String> sources();

    @Nullable String tags();

    @Nullable String type();

    String version();
}
