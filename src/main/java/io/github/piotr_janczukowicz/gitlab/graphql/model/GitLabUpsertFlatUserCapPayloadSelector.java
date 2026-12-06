package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import java.util.List;
import org.jspecify.annotations.Nullable;

public interface GitLabUpsertFlatUserCapPayloadSelector {

    @Nullable String clientMutationId();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Double dailyCap();

    /** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
    @Experimental
    @Nullable Boolean dailyCapEnabled();

    List<String> errors();

    @Nullable Double flatUserCap();

    @Nullable Boolean flatUserCapEnabled();
}
