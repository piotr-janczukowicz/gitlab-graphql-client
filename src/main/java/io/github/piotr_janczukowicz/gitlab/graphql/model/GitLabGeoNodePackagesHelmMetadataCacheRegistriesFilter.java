package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter(
        @Nullable List<String> ids,
        @Nullable GitLabReplicationStateEnum replicationState,
        @Nullable GitLabVerificationStateEnum verificationState,
        @Deprecated(since = "17.9") @Nullable String keyword,
        @Nullable GitLabGeoRegistrySort sort) {
    public GitLabGeoNodePackagesHelmMetadataCacheRegistriesFilter {
        ids = ListUtils.copy(ids);
    }
}
