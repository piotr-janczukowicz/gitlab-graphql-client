package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

public interface GitLabPackagesProtectionRuleSelector {

    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable GitLabPackagesProtectionRuleAccessLevelForDelete minimumAccessLevelForDelete();

    @Nullable GitLabPackagesProtectionRuleAccessLevel minimumAccessLevelForPush();

    String packageNamePattern();

    GitLabPackagesProtectionRulePackageType packageType();
}
