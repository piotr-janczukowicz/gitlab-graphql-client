package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityPreferredLicenseSourceConfiguration;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSetLicenseConfigurationSourcePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import org.jspecify.annotations.Nullable;

final class GitLabSetLicenseConfigurationSourcePayloadSelectorImpl
        implements GitLabSetLicenseConfigurationSourcePayloadSelector {

    private final Cursor cursor;

    GitLabSetLicenseConfigurationSourcePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public List<String> errors() {
        return cursor.requiredScalarList("errors", LeafType.STRING);
    }

    @Override
    public @Nullable GitLabSecurityPreferredLicenseSourceConfiguration licenseConfigurationSource() {
        return cursor.scalar(
                "licenseConfigurationSource",
                LeafType.ofEnum(
                        GitLabSecurityPreferredLicenseSourceConfiguration::of,
                        GitLabSecurityPreferredLicenseSourceConfiguration.SBOM));
    }
}
