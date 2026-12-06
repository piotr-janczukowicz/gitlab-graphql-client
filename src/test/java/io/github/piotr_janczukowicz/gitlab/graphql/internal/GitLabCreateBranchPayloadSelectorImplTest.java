package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBranchSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCreateBranchPayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"branch\":{\"name\": \"x\"}" + "," + "\"clientMutationId\":\"x\""
            + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCreateBranchPayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.branch(GitLabBranchSelector::name));
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCreateBranchPayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCreateBranchPayloadSelectorImpl::new,
                GitLabCreateBranchPayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"));
    }
}
