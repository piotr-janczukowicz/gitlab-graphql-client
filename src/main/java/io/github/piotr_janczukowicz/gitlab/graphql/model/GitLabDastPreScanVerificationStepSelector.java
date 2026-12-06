package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabDastPreScanVerificationStepSelector {

    @Nullable GitLabDastPreScanVerificationCheckType checkType();

    List<String> errors();

    /** @deprecated Deprecated in the API description. */
    @Deprecated(since = "15.10")
    @Nullable String name();

    boolean success();
}
