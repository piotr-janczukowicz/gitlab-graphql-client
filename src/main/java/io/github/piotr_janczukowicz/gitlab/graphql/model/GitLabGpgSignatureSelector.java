package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabGpgSignatureSelector {

    @Nullable String commitSha();

    @Nullable String gpgKeyPrimaryKeyid();

    @Nullable String gpgKeyUserEmail();

    @Nullable String gpgKeyUserName();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    @Nullable GitLabVerificationStatus verificationStatus();
}
