package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.math.BigInteger;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@Experimental
public record GitLabArtifactCentralRepositoryDetailsPackagesFilter(
        @Experimental @Nullable String search,
        @Experimental @Nullable Instant createdAfter,
        @Experimental @Nullable Instant createdBefore,
        @Experimental @Nullable Instant lastDownloadedBefore,
        @Experimental @Nullable BigInteger sizeMin,
        @Experimental @Nullable BigInteger sizeMax) {}
