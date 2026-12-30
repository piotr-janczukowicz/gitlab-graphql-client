package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralArtifactFilter;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactCentralRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryManifestsBulkDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"deletedCount\":1" + ","
            + "\"errors\":[\"x\"]" + "," + "\"repository\":{\"artifactFilters\": [\"NAME\"]}" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryManifestsBulkDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.deletedCount());
        values.add(selector.errors());
        values.add(selector.repository(GitLabArtifactCentralRepositorySelector::artifactFilters));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryManifestsBulkDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryManifestsBulkDeletePayloadSelectorImpl::new,
                GitLabArtifactRegistryManifestsBulkDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, List.of("x"), List.of(GitLabArtifactCentralArtifactFilter.NAME));
    }
}
