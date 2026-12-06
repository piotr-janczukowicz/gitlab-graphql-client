package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBulkDestroyJobArtifactsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"destroyedCount\":1" + ","
            + "\"destroyedIds\":[\"x\"]" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabBulkDestroyJobArtifactsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.destroyedCount());
        values.add(selector.destroyedIds());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabBulkDestroyJobArtifactsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabBulkDestroyJobArtifactsPayloadSelectorImpl::new,
                GitLabBulkDestroyJobArtifactsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, List.of("x"), List.of("x"));
    }
}
