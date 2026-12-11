package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabUserMemberRoleSelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    <R extends @Nullable Object> @Nullable R adminRole(Function<GitLabAdminMemberRoleSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R memberRole(Function<GitLabMemberRoleSelector, R> selection);

    <R extends @Nullable Object> R user(Function<GitLabUserCoreSelector, R> selection);
}
