package io.github.piotr_janczukowicz.gitlab.graphql.model;

import java.math.BigInteger;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitLabConnectedAgentSelector {

    @Nullable Instant connectedAt();

    @Nullable BigInteger connectionId();

    <R extends @Nullable Object> @Nullable R metadata(Function<GitLabAgentMetadataSelector, R> selection);

    <R extends @Nullable Object> List<R> warnings(Function<GitLabAgentWarningSelector, R> selection);
}
