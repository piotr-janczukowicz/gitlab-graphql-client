package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabTerraformStateProtectionRuleSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabTerraformStateProtectionRuleAllowedFrom allowedFrom();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    GitLabTerraformStateProtectionRuleAccessLevel minimumAccessLevelForWrite();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String stateName();
}
