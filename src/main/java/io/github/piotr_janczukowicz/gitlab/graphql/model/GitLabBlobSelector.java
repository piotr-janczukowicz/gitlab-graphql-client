package io.github.piotr_janczukowicz.gitlab.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitLabBlobSelector {

    String flatPath();

    String id();

    @Nullable String lfsOid();

    @Nullable String mode();

    String name();

    String path();

    String sha();

    GitLabEntryType type();

    @Nullable String webPath();

    @Nullable String webUrl();
}
