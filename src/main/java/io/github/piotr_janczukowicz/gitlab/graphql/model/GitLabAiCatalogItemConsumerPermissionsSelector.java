package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabAiCatalogItemConsumerPermissionsSelector {

    boolean adminAiCatalogItemConsumer();

    boolean executeAiCatalogItem();

    boolean readAiCatalogItemConsumer();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean readAiCatalogItemConsumerVariable();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    boolean updateAiCatalogItemConsumerVariable();
}
