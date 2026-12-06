package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityAttributeProjectUpdatePayloadSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"addedCount\":1" + "," + "\"clientMutationId\":\"x\"" + "," + "\"errors\":[\"x\"]" + ","
                    + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"removedCount\":1" + "}";

    private static List<Object> readWithArguments(
            final GitLabSecurityAttributeProjectUpdatePayloadSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.addedCount());
        values.add(selector.clientMutationId());
        values.add(selector.errors());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.removedCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityAttributeProjectUpdatePayloadSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityAttributeProjectUpdatePayloadSelectorImpl::new,
                GitLabSecurityAttributeProjectUpdatePayloadSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, "x", List.of("x"), 1.5, 1);
    }
}
