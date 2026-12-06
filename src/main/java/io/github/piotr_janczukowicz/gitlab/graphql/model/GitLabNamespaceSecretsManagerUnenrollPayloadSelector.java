package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabNamespaceSecretsManagerUnenrollPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R enrollment(Function<GitLabSecretsManagerEnrollmentSelector, R> selection);

    List<String> errors();
}
