package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabCdApplicationPermissionsSelector {

    boolean createCdApplicationFlowDefinition();

    boolean createCdApplicationLink();

    boolean createCdRollout();

    boolean createCdService();

    boolean createCdVersionSet();

    boolean readCdApplication();

    boolean resolveCdRolloutGate();

    boolean updateCdApplication();

    boolean updateCdService();
}
