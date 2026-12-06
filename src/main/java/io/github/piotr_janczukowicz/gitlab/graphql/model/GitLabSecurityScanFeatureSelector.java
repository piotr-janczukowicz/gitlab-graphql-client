package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSecurityScanFeatureSelector {

    boolean available();

    boolean canEnableByMergeRequest();

    boolean canUserConfigure();

    @Nullable String configurationPath();

    boolean configured();

    @Nullable String metaInfoPath();

    boolean onDemandAvailable();

    <R extends @Nullable Object> @Nullable R securityFeatures(Function<GitLabSecurityFeatureSelector, R> selection);

    String type();
}
