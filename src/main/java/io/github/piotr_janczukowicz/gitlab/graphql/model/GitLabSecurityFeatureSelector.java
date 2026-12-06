package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityFeatureSelector {

    @Nullable String anchor();

    @Nullable String configurationHelpPath();

    String description();

    String helpPath();

    String name();

    <R extends @Nullable Object> @Nullable R secondary(Function<GitLabSecondarySecurityFeatureSelector, R> selection);

    @Nullable String shortName();

    String type();
}
