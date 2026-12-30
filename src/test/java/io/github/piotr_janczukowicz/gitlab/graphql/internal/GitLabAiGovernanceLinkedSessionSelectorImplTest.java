package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiGovernanceLinkedSessionSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"flowType\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiGovernanceLinkedSessionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.flowType());
        values.add(selector.id());
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiGovernanceLinkedSessionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiGovernanceLinkedSessionSelectorImpl::new,
                GitLabAiGovernanceLinkedSessionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x");
    }
}
