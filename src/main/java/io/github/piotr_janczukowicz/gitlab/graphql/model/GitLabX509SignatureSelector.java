package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabX509SignatureSelector {

    @Nullable String commitSha();

    <R extends @Nullable Object> @Nullable R project(Function<GitLabProjectSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitLabUserCoreSelector, R> selection);

    @Nullable GitLabVerificationStatus verificationStatus();

    <R extends @Nullable Object> @Nullable R x509Certificate(Function<GitLabX509CertificateSelector, R> selection);
}
