package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSubscriptionActivatePayloadSelector {

    @Nullable String clientMutationId();

    List<String> errors();

    <R extends @Nullable Object> List<R> futureSubscriptions(
            Function<GitLabSubscriptionFutureEntrySelector, R> selection);

    <R extends @Nullable Object> @Nullable R license(Function<GitLabCurrentLicenseSelector, R> selection);
}
