package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabEnvironmentSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNestedEnvironmentSelectorImplTest {

    private static final String RESPONSE = "{" + "\"environment\":{\"autoDeleteAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"name\":\"x\"" + "," + "\"size\":1" + "}";

    private static List<Object> readWithArguments(final GitLabNestedEnvironmentSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.environment(GitLabEnvironmentSelector::autoDeleteAt));
        values.add(selector.name());
        values.add(selector.size());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNestedEnvironmentSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNestedEnvironmentSelectorImpl::new,
                GitLabNestedEnvironmentSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(Instant.parse("2024-05-01T10:15:30Z"), "x", 1);
    }
}
