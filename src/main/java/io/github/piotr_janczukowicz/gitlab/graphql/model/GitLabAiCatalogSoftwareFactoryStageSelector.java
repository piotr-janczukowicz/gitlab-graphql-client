package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogSoftwareFactoryStageSelector {

    @Nullable String catalogFlowId();

    boolean checkpoint();

    boolean enabled();

    @Nullable String foundationalFlowReference();

    String key();

    boolean manual();

    boolean markMergeRequestsReady();

    @Nullable GitLabJson metadata();

    @Nullable String status();
}
