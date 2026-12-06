package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAscpSecurityContextSelector {

    @Nullable String authenticationModel();

    @Nullable String authorizationModel();

    @Nullable String dataSensitivity();

    String id();

    <R extends @Nullable Object> R scan(Function<GitLabAscpScanSelector, R> selection);

    List<GitLabAscpSecurityBoundary> securityBoundary();

    <R extends @Nullable Object> Connection<R> securityGuidelines(
            Paging paging, Function<GitLabAscpSecurityGuidelineSelector, R> selection);

    @Nullable String summary();
}
