package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.time.LocalDate;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGroupSecretsPermissionSelector {

    List<GitLabSecretsManagementAction> actions();

    @Nullable LocalDate expiredAt();

    <R extends @Nullable Object> @Nullable R grantedBy(Function<GitLabUserCoreSelector, R> selection);

    <R extends @Nullable Object> R group(Function<GitLabGroupSelector, R> selection);

    <R extends @Nullable Object> R principal(Function<GitLabPrincipalSelector, R> selection);
}
