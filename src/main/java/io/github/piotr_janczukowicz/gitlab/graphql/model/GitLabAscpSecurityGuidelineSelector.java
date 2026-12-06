package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAscpSecurityGuidelineSelector {

    @Nullable String businessContext();

    String id();

    @Nullable String legitimateUse();

    String name();

    String operation();

    @Nullable String securityBoundary();

    GitLabAscpSeverity severityIfViolated();
}
