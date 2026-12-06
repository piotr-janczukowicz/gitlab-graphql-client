package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabLicenseSelector {

    String name();

    <R extends @Nullable Object> List<R> policyViolations(Function<GitLabPolicyDismissalSelector, R> selection);

    @Nullable String spdxIdentifier();

    @Nullable String url();
}
