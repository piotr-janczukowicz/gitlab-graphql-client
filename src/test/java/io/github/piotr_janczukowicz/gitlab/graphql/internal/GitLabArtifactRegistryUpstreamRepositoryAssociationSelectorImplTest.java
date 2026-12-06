package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositoryFormat;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryUpstreamRepositorySummarySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"position\":1" + ","
            + "\"upstreamRepository\":{\"format\": \"DOCKER\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.position());
        values.add(selector.upstreamRepository(GitLabArtifactRegistryUpstreamRepositorySummarySelector::format));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImpl::new,
                GitLabArtifactRegistryUpstreamRepositoryAssociationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, GitLabArtifactRegistryRepositoryFormat.DOCKER);
    }
}
