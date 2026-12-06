package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabSshSignatureSelector {

    @Nullable String commitSha();

    <R extends @Nullable Object> @Nullable R key(Function<GitLabKeySelector, R> selection);

    @Nullable String keyFingerprintSha256();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    @Nullable GitLabVerificationStatus verificationStatus();
}
