package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabPolicyLicenseScanningViolationSelector {

    List<String> dependencies();

    String license();

    @Nullable String url();
}
