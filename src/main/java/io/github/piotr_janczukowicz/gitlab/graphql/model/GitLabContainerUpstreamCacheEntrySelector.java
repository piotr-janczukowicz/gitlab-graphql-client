package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitLabContainerUpstreamCacheEntrySelector {

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String contentType();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Instant createdAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant downloadedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    int downloadsCount();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String fileMd5();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String fileSha1();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String id();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    String relativePath();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    BigInteger size();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    Instant updatedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Instant upstreamCheckedAt();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable String upstreamEtag();
}
