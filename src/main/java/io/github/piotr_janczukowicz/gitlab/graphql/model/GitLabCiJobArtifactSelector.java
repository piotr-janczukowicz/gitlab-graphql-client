package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitLabCiJobArtifactSelector {

    @Nullable String downloadPath();

    @Nullable Instant expireAt();

    boolean expired();

    @Nullable GitLabJobArtifactFileType fileType();

    String id();

    @Nullable String name();

    BigInteger size();
}
