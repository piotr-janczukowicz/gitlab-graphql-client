package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabMergeRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
            + "\"mergeRequest\":{\"allowCollaboration\": true}" + "," + "\"removedRelationIds\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.mergeRequest(GitLabMergeRequestSelector::allowCollaboration));
        values.add(selector.removedRelationIds());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImpl::new,
                GitLabMergeRequestDestroyWorkItemRelationsPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of("x"), true, List.of("x"));
    }
}
