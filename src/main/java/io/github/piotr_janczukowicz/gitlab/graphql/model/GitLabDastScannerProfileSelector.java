package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabDastScannerProfileSelector {

    @Nullable String editPath();

    String id();

    @Nullable String profileName();

    List<String> referencedInSecurityPolicies();

    @Nullable GitLabDastScanTypeEnum scanType();

    boolean showDebugMessages();

    @Nullable Integer spiderTimeout();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.8")
    List<String> tagList();

    @Nullable Integer targetTimeout();

    boolean useAjaxSpider();
}
