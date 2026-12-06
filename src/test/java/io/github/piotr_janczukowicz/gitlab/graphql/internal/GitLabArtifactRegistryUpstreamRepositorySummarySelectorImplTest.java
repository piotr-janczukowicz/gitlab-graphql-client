package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryUpstreamRepositorySummarySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"format\":\"DOCKER\"" + "," + "\"id\":\"x\"" + "," + "\"kind\":\"HOSTED\"" + "," + "\"name\":\"x\""
                    + "," + "\"settings\":{\"lastHealthStatus\": \"UNKNOWN\"}" + "," + "\"sizeBytes\":\"1\"" + ","
                    + "\"userPermissions\":{\"createArtifact\": true}" + "," + "\"visibility\":\"PRIVATE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryUpstreamRepositorySummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.format());
        values.add(selector.id());
        values.add(selector.kind());
        values.add(selector.name());
        values.add(
                selector.settings(GitLabArtifactRegistryUpstreamRepositorySummarySettingsSelector::lastHealthStatus));
        values.add(selector.sizeBytes());
        values.add(selector.userPermissions(GitLabArtifactRegistryRepositoryPermissionsSelector::createArtifact));
        values.add(selector.visibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryUpstreamRepositorySummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryUpstreamRepositorySummarySelectorImpl::new,
                GitLabArtifactRegistryUpstreamRepositorySummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabArtifactRegistryRepositoryFormat.DOCKER,
                        "x",
                        GitLabArtifactRegistryUpstreamRepositoryKind.HOSTED,
                        "x",
                        GitLabArtifactRegistryHealthStatus.UNKNOWN,
                        BigInteger.ONE,
                        true,
                        GitLabArtifactRegistryRepositoryVisibility.PRIVATE);
    }
}
