package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGoogleCloudLoggingConfigurationTypeSelector {

    boolean active();

    String clientEmail();

    String googleProjectIdName();

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    String id();

    String logIdName();

    String name();
}
