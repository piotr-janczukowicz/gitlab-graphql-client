package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabEnabledSecurityScansSelector {

    boolean apiFuzzing();

    boolean clusterImageScanning();

    boolean containerScanning();

    boolean coverageFuzzing();

    boolean dast();

    boolean dependencyScanning();

    boolean ready();

    boolean sarif();

    boolean sast();

    boolean secretDetection();
}
