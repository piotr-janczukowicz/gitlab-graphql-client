package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCustomAttributeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDeleteProjectCustomAttributePayloadSelectorImplTest {

    private static final String RESPONSE = "{" + "\"clientMutationId\":\"x\"" + ","
            + "\"customAttribute\":{\"key\": \"x\"}" + "," + "\"errors\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(
            final GitLabDeleteProjectCustomAttributePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.clientMutationId());
        values.add(selector.customAttribute(GitLabCustomAttributeSelector::key));
        values.add(selector.errors());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDeleteProjectCustomAttributePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDeleteProjectCustomAttributePayloadSelectorImpl::new,
                GitLabDeleteProjectCustomAttributePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", List.of("x"));
    }
}
