package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiFlowCapabilitySelectorImplTest {

    private static final String RESPONSE = "{" + "\"metadata\":\"text\"" + "," + "\"name\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiFlowCapabilitySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.metadata());
        values.add(selector.name());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiFlowCapabilitySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiFlowCapabilitySelectorImpl::new,
                GitLabAiFlowCapabilitySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(GitLabJson.of("text"), "x");
    }
}
