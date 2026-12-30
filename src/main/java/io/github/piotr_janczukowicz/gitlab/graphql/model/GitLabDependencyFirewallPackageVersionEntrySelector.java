package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabDependencyFirewallPackageVersionEntrySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    List<String> exceptions();

    String name();

    @Nullable String reason();

    @Nullable String referenceLink();

    String version();
}
