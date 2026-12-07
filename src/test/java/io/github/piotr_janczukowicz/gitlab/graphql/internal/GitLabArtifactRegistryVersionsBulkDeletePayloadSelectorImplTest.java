package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabArtifactRegistryRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactRegistryVersionsBulkDeletePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"deletedCount\":1" + ","
            + "\"errors\":[\"x\"]" + "," + "\"repository\":{\"artifactsCount\": \"1\"}" + "}";

    private static List<Object> readWithArguments(
            final GitLabArtifactRegistryVersionsBulkDeletePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.deletedCount());
        values.add(selector.errors());
        values.add(selector.repository(GitLabArtifactRegistryRepositorySelector::artifactsCount));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactRegistryVersionsBulkDeletePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactRegistryVersionsBulkDeletePayloadSelectorImpl::new,
                GitLabArtifactRegistryVersionsBulkDeletePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, List.of("x"), BigInteger.ONE);
    }
}
