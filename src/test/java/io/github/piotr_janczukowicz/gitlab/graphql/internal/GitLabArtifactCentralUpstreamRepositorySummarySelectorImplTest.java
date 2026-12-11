package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralHealthStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositoryVisibility;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositoryKind;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralUpstreamRepositorySummarySelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"format\":\"DOCKER\"" + "," + "\"id\":\"x\"" + "," + "\"kind\":\"HOSTED\"" + "," + "\"name\":\"x\""
                    + "," + "\"settings\":{\"lastHealthStatus\": \"UNKNOWN\"}" + "," + "\"sizeBytes\":\"1\"" + ","
                    + "\"userPermissions\":{\"createArtifact\": true}" + "," + "\"visibility\":\"PRIVATE\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactCentralUpstreamRepositorySummarySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.format());
        values.add(selector.id());
        values.add(selector.kind());
        values.add(selector.name());
        values.add(selector.settings(GitLabArtifactCentralUpstreamRepositorySummarySettingsSelector::lastHealthStatus));
        values.add(selector.sizeBytes());
        values.add(selector.userPermissions(GitLabArtifactCentralRepositoryPermissionsSelector::createArtifact));
        values.add(selector.visibility());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralUpstreamRepositorySummarySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralUpstreamRepositorySummarySelectorImpl::new,
                GitLabArtifactCentralUpstreamRepositorySummarySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabArtifactCentralRepositoryFormat.DOCKER,
                        "x",
                        GitLabArtifactCentralUpstreamRepositoryKind.HOSTED,
                        "x",
                        GitLabArtifactCentralHealthStatus.UNKNOWN,
                        BigInteger.ONE,
                        true,
                        GitLabArtifactCentralRepositoryVisibility.PRIVATE);
    }
}
