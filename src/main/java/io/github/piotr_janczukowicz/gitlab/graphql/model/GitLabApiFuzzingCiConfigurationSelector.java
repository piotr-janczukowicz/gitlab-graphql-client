package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabApiFuzzingCiConfigurationSelector {

    List<GitLabApiFuzzingScanMode> scanModes();

    <R extends @Nullable Object> List<R> scanProfiles(Function<GitLabApiFuzzingScanProfileSelector, R> selection);
}
